package src.com.banking.model;

public class Customer {
	private int customer_id;
	private String customer_name;
	private String email;
	private String phone;
	
	public Customer(int customer_id, String customer_name, String email, String phone) {
		super();
		this.customer_id  = customer_id;
		this.customer_name = customer_name;
		this.email = email;
		this.phone = phone;
	}

	public int getCustomer_id() {
		return customer_id;
	}

	public String getCustomer_name() {
		return customer_name;
	}

	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
}
