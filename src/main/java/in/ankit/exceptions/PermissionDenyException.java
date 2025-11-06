package in.ankit.exceptions;

@SuppressWarnings("serial")
public class PermissionDenyException extends RuntimeException {
    public PermissionDenyException(String message) {
        super(message);
    }
}
