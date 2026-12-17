package src.com.banking.model;

import java.time.LocalDate;

public class SavingsAccount extends Account {
	private static final double MIN_BALANCE = 100;
	
	public SavingsAccount(long account_number, int customer_id, double balance, LocalDate date) {
		super(account_number, customer_id, balance, date);
		this.account_type = "Savings";
	}
	
	@Override
	public double getMinBalance() {
		return MIN_BALANCE;
	}

	
}
