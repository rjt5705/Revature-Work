package src.com.banking.utility;

public class ValidationUtility {
	public static boolean isValidEmail(String email) {
		//Makes sure it contains @ and .com
	    String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.com$";
	    return email != null && email.matches(regex);
	}
	
	public static boolean isValidPhone(String phone) {
		//Contains atleast 10 digits
		String regex = "^(\\+1[-. ]?)?\\(?[2-9][0-9]{2}\\)?[-. ]?[2-9][0-9]{2}[-. ]?[0-9]{4}$";
	    return phone != null && phone.matches(regex);
	}
}
