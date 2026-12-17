package src.com.banking.exception;

public class InsufficientBalanceException extends Exception {
	public InsufficientBalanceException(String str) {
		super(str);
	}
}
