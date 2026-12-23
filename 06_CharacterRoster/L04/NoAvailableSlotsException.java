package L03;
import L01.*;

public class NoAvailableSlotsException extends RuntimeException {
    public NoAvailableSlotsException() {
        super("No available slots.");
    }
}