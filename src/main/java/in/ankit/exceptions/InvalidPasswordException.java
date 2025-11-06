package in.ankit.exceptions;

@SuppressWarnings("serial")
public class InvalidPasswordException extends RuntimeException {
    public InvalidPasswordException(String message) {
        super(message);
    }
}
