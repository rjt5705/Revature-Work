package src.com.banking.model;

import java.time.LocalDateTime;

public class Transaction {
	private int transaction_id;
	private long account_number;
	private String transaction_type;
	private double amount;
	private String transaction_reference;
	private LocalDateTime transaction_date;
	
	public Transaction(int transaction_id, long account_number, String transaction_type, double amount,
			String transaction_reference, LocalDateTime transaction_date) {
		super();
		this.transaction_id = transaction_id;
		this.account_number = account_number;
		this.transaction_type = transaction_type;
		this.amount = amount;
		this.transaction_reference = transaction_reference;
		this.transaction_date = transaction_date;
	}

	public int getTransaction_id() {
		return transaction_id;
	}

	public void setTransaction_id(int transaction_id) {
		this.transaction_id = transaction_id;
	}

	public long getAccount_number() {
		return account_number;
	}

	public void setAccount_number(long account_number) {
		this.account_number = account_number;
	}

	public String getTransaction_type() {
		return transaction_type;
	}

	public void setTransaction_type(String transaction_type) {
		this.transaction_type = transaction_type;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getTransaction_reference() {
		return transaction_reference;
	}

	public void setTransaction_reference(String transaction_reference) {
		this.transaction_reference = transaction_reference;
	}

	public LocalDateTime getTransaction_date() {
		return transaction_date;
	}

	public void setTransaction_date(LocalDateTime transaction_date) {
		this.transaction_date = transaction_date;
	}

	@Override
	public String toString() {
		return "Transaction [transaction_id=" + transaction_id + ", account_number=" + account_number
				+ ", transaction_type=" + transaction_type + ", amount=" + amount + ", transaction_reference="
				+ transaction_reference + ", transaction_date=" + transaction_date + "]";
	}
	
	
	
	
}
