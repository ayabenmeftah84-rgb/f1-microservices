package tn.f1.driver;

public class DuplicateCarNumberException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1629834204944133875L;

	public DuplicateCarNumberException(String message) { super(message); }
}