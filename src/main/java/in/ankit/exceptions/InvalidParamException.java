package in.ankit.exceptions;

@SuppressWarnings("serial")
public class InvalidParamException extends RuntimeException {
    public InvalidParamException(String message) {
        super(message);
    }
}
