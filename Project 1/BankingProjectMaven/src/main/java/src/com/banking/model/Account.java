package src.com.banking.model;

import java.time.LocalDate;

import src.com.banking.utility.AccountNumberGenerator;

public abstract class Account {
	protected long account_number;
	protected int customer_id;
	protected String account_type;
	protected double balance;
	protected LocalDate date;
	
	public Account(long account_number, int customer_id, double balance, LocalDate date) {
		super();
		this.account_number = account_number;
		this.customer_id = customer_id;
		account_type = null;
		this.balance = balance;
		this.date = date;
	}

	public long getAccount_number() {
		return account_number;
	}

	public void setAccount_number(long account_number) {
		this.account_number = account_number;
	}

	public int getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(int customer_id) {
		this.customer_id = customer_id;
	}

	public String getAccount_type() {
		return account_type;
	}

	public void setAccount_type(String account_type) {
		this.account_type = account_type;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	public double getMinBalance() {
		return 0;
	}

	@Override
	public String toString() {
		return "Account [account_number=" + account_number + ", customer_id=" + customer_id + ", account_type="
				+ account_type + ", balance=" + balance + ", Date=" + date  + "]";
	}
	
}
