package hotel;

/** Custom checked exception used for all business-rule errors (Exception Handling). */
public class HotelException extends Exception {
    private static final long serialVersionUID = 1L;

    public HotelException(String message) {
        super(message);
    }
}
