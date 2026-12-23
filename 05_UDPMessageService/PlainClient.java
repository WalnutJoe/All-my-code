package COSC118;

import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

/**
 * A simple class that lets the user 
 * @author Billy Spelchan, Chaoping Guo
 * @version 1.1
 */
public class PlainClient {

	// ***** INSTANCE VARIABLES ****
    private DatagramSocket sock;
    private Scanner input;
    private InetAddress host;
    private int port;

    /**
     * Standard constructor.
     */
    public PlainClient(InetAddress host, int port) {
        System.out.println("""
            Message server plainClient
            ==========================""");
        input = new Scanner(System.in);
        this.host = host;
        this.port = port;
    }

    /**
     * Main loop. Use this to start the client.
     */
    public void start() {
        try {
            sock = new DatagramSocket();
            int choice = 0;
            do {
                System.out.println("""
                        0. Run tests and exit
                        1. Store message
                        2. Retrieve message
                        3. Remote shutdown
                        4. Quit without shutting down server""");
                System.out.print("choice: ");
                choice = input.nextInt();
                input.nextLine();
                switch (choice) {
                    case 0 -> runTests();
                    case 1 -> storeMessage();
                    case 2 -> retrieveMessage();
                    case 3 -> remoteShutdown();
                    case 4 -> System.out.println("goodbye.");
                    default -> System.out.println("Invalid choice");
                }
                System.out.println();
            } while ((choice != 0) && (choice != 3) && (choice != 4));
            sock.close();
        } catch (SocketException e) {
            System.out.println("SocketException - can't create socket");
        }
    }

    /**
     * A simple test suite used to verify that the server is working the way 
     * it should. Shuts down server as last action so keep that in mind.
     */
    public void runTests() {
        rawSend(new byte[] {7, 2, 0, 0, 0}); // bad header
        rawSend(new byte[] {42, 2, 0, 0, 0}); // bad version
        rawSend(new byte[] {42, 1, 0, 0, 0}); //invalid command
        rawSend(new byte[] {42, 1, 1, 0, 0}); //set slot 0 to to null
        rawSend(new byte[] {42, 1, 1, 5, 5, 84,101,115,116,33}); // set slot 5 to "Test!"
        rawSend(new byte[] {42, 1, 2, 5}); // Retrieve test!
        // exit
        rawSend(new byte[] {42, 1, 3, 0, 0}); // invalid shutdown
        rawSend(new byte[] {42, 1, 3, 81, 33}); // valid shutdown
    }

    /**
     * Handles the Store command by prompting for slot and message then
     * sending the command.
     */
    private void storeMessage() {
        System.out.print("Which message would you like to set on server? ");
        int slot = input.nextInt();
        input.nextLine();
        System.out.print("What is your message? ");
        String message = input.nextLine();
        byte[] msg = message.getBytes(StandardCharsets.UTF_8);
        byte[] raw = new byte[msg.length + 5];
        System.arraycopy(msg, 0, raw, 5, msg.length);
        raw[0] = 42;
        raw[1] = 1;
        raw[2] = 1;
        raw[3] = (byte) slot;
        raw[4] = (byte) (msg.length);
        rawSend(raw);
    }

    /**
     * Handles retrieving message by prompting for the slot to retrieve then
     * sending the command to the server.
     */
    private void retrieveMessage() {
        byte[] buf = {42, 1, 2, 0};
        System.out.print("Which message would you like to retrieve? ");
        buf[3] = input.nextByte();
        input.nextLine();
        rawSend(buf);
    }

    /**
     * Issues the remote shutdown command.
     */
    private void remoteShutdown() {
        rawSend(new byte[] {42, 1, 3, 81, 33});
    }

    /**
     * Sends the indicated array of data to the server.
     * 
     * @param rawData An array of bytes to send to the server.
     */
    public void rawSend(byte[] rawData) {
        try {
            DatagramPacket packet = new DatagramPacket(rawData, rawData.length, host, port );
            sock.send(packet);
            //System.out.println("sent bytes " + Arrays.toString(rawData));
            readResponse();

        } catch (Exception e) {
            System.out.println("Problem connecting to server");
        }
    }

    /**
     * Handles the response from the server
     */
    public void readResponse() {
        byte[] buffer = new byte[132];
        DatagramPacket p = new DatagramPacket(buffer, 132);
        try {
            sock.receive(p);
            int code = buffer[0];
            int length = buffer[1];
            String s = new String(buffer, 2, length, StandardCharsets.UTF_8);
            switch (code) {
                case 1 -> System.out.println("Overwrote: " + s);
                case 2 -> System.out.println("Message: " + s);
                case 3 -> System.out.println("Shutdown message: " + s);
                default -> System.out.println("ERROR: " + s);
            }
        } catch (Exception e) {
            System.out.println("Problem reading response");
        }
    }

    /**
     * runs the client.
     * @param args no command line arguments used
     */
    public static void main(String[] args) {
        // Default port and host
        int port = 4243;
        InetAddress host = null;
        try{
        host = InetAddress.getLocalHost();
        } catch (Exception e) {
            System.out.println("localhost unavailable.");
            throw new RuntimeException(e);
        }
        // Parse port and host from arguments
        for (int i=0; i<args.length; i++){
            if (args[i].equals("-p")){
                port = Integer.parseInt(args[i+1]);
            } else if (args[i].startsWith("-p")) {
                port = Integer.parseInt(args[i].substring(2));
            }
            try {
                if (args[i].equals("-h")) {
                    host = InetAddress.getByName(args[i + 1]);
                } else if (args[i].startsWith("-h")) {
                    host = InetAddress.getByName(args[i].substring(2));
                }
            } catch (Exception e) {
                System.out.println("Problem parsing host.");
                throw new RuntimeException(e);
            }

        }

        PlainClient server = new PlainClient(host, port);
        server.start();
    }
}
