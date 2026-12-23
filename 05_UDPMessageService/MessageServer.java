package COSC118;

// TODO Step 1.1 Name and Student number
import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/**
 * Protocol:
 * byte 0 - header (should be 42)
 * byte 1 - version (should be 1)
 * byte 2 - command:
 *      1 STORE message ( followed by slot (0-127), length(up to 127 chars), message
 *        responds {1, length, old_message...}
 *      2 RETRIEVE message (followed by slot)
 *        responds {2, length, existing_message...}
 *      3 remote SHUTDOWN (followed by bytes 81 33)
 *        responds {3, 35, "So long and thanks for all the fish" as bytes}
 */
public class MessageServer {

    public static final int HEADER_OFFSET = 0;
    public static final int VERSION_OFFSET = 1;
    public static final int COMMAND_OFFSET = 2;
    public static final int SLOT_OFFSET = 3; // for store and receive
    public static final int LENGTH_OFFSET = 4; // for store
    public static final int DATA_OFFSET = 5; // for store


    public static void main(String[] args) {
        // default port
        int port = 4243;
        // process port if -p option is specified
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-p")) {
                port = Integer.parseInt(args[i + 1]);
            } else if (args[i].startsWith("-p")) {
                port = Integer.parseInt(args[i].substring(2));
            }
        }
        try {
            // Step 1.2 create datagram socket
            DatagramSocket server = new DatagramSocket(port);
            System.out.println("Server running on port " + port);

            // Step 1.3 set up a buffer and storage for the 128 slots
            byte[] buffer = new byte[132];
            byte[][] slots = new byte[128][]; // jagged array
            for (int i = 0; i < slots.length; i++) {
                slots[i] = ("slot " + i).getBytes(StandardCharsets.UTF_8);
            }

            boolean alive = true; // set to false if proper shutdown command received
            while (alive) {
                // Step 1.4 accept a datagram from the user
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                server.receive(packet);

                // 注意：DatagramPacket 的缓冲区是复用的，要复制一份有效数据
                byte[] data = Arrays.copyOf(packet.getData(), packet.getLength());

                if (data[HEADER_OFFSET] != 42) {
                    System.out.println("Header was not valid.");
                    sendResponse(server, packet, -1, "Invalid message Type".getBytes(StandardCharsets.UTF_8));
                } else if (data[VERSION_OFFSET] > 1) {
                    System.out.println("Newer version being used");
                    sendResponse(server, packet, -1, "Version greater than 1".getBytes(StandardCharsets.UTF_8));
                } else {
                    switch (data[COMMAND_OFFSET]) {
                        case 1: // STORE
                            // Step 1.6 Handle store command
                            int storeSlot = data[SLOT_OFFSET] & 0x7F; // 0–127
                            int msgLen = data[LENGTH_OFFSET] & 0x7F;
                            if (storeSlot < 0 || storeSlot >= 128) {
                                sendResponse(server, packet, -1, "Invalid slot".getBytes(StandardCharsets.UTF_8));
                                break;
                            }
                            if (msgLen != data.length - DATA_OFFSET) {
                                sendResponse(server, packet, -1, "Length mismatch".getBytes(StandardCharsets.UTF_8));
                                break;
                            }
                            byte[] oldMsg = slots[storeSlot];
                            byte[] newMsg = Arrays.copyOfRange(data, DATA_OFFSET, DATA_OFFSET + msgLen);
                            sendResponse(server, packet, 1, oldMsg); // 先回旧消息
                            slots[storeSlot] = newMsg; // 再更新
                            break;

                        case 2: // RETRIEVE
                            // Step 1.7 Handle retrieve command
                            int retrSlot = data[SLOT_OFFSET] & 0x7F;
                            if (retrSlot < 0 || retrSlot >= 128) {
                                sendResponse(server, packet, -1, "Invalid slot".getBytes(StandardCharsets.UTF_8));
                                break;
                            }
                            sendResponse(server, packet, 2, slots[retrSlot]);
                            break;

                        case 3: // SHUTDOWN
                            // Step 1.8 Handle remote shutdown command
                            if (data.length >= 5 && data[SLOT_OFFSET] == 81 && data[LENGTH_OFFSET] == 33) {
                                sendResponse(server, packet, 3,
                                        "So long and thanks for all the fish".getBytes(StandardCharsets.UTF_8));
                                alive = false;
                            } else {
                                sendResponse(server, packet, -1,
                                        "Invalid shutdown attempt".getBytes(StandardCharsets.UTF_8));
                            }
                            break;

                        default:
                            // Step 1.9 Handle unknown messages
                            sendResponse(server, packet, -1, "Unknown command!".getBytes(StandardCharsets.UTF_8));
                            break;
                    }
                }
            }
            // Step 1.10 close the server
            server.close();
            System.out.println("Server shut down.");
        } catch (IOException ioe) {
            System.out.println("Problem connecting " + ioe.getMessage());
        }
    }

    public static void sendResponse(DatagramSocket server, DatagramPacket clientPacket, int code, byte[] message)
            throws IOException {
        byte[] buffer = new byte[message.length + 2];
        buffer[0] = (byte) code;
        buffer[1] = (byte) message.length;
        System.arraycopy(message, 0, buffer, 2, message.length);
        System.out.println(Arrays.toString(buffer)); // for debugging
        // Step 1.5 send our response to the client
        DatagramPacket response = new DatagramPacket(buffer, buffer.length, clientPacket.getAddress(),
                clientPacket.getPort());
        server.send(response);
    }
}
