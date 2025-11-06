package in.ankit.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AppException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ErrorCode errorCode;
}