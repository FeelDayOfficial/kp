package lab8.exception;

// Власне виключення для помилки структури запису (CSV)
public class InvalidRecordException extends Exception {

    public InvalidRecordException(String message) {
        super(message);
    }
}