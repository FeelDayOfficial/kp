package lab8.exception;

// Власне виключення для помилки ID (бізнес-логіка)
public class InvalidIdException extends Exception {

    public InvalidIdException(String message) {
        super(message);
    }
}