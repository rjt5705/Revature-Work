package src.com.banking.utility;

import java.util.Random;

public class AccountNumberGenerator {
	private static final Random random = new Random();

    public static long generateAccountNumber() {
        return random.nextLong(Long.MAX_VALUE) + 1;
    }
}
