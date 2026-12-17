package src.com.banking.operations;

import java.sql.SQLException;
import java.util.List;

import src.com.banking.exception.InsufficientBalanceException;
import src.com.banking.exception.InvalidAccountException;
import src.com.banking.model.Account;
import src.com.banking.model.Customer;
import src.com.banking.model.Transaction;

public interface BankingOperations {
	Customer createCustomer(String customer_name, String email, String phone) throws SQLException;
	Account createAccount(int customer_id, String accountType) throws SQLException, InvalidAccountException;
	Customer viewCustomer(int customer_id) throws Exception;
	Account viewAccount(long account_number) throws InvalidAccountException, SQLException;
	void deposit(long account_number, double amount) throws InvalidAccountException, SQLException, IllegalArgumentException;
	void withdraw(long account_number, double amount) throws InvalidAccountException, InsufficientBalanceException, SQLException, IllegalArgumentException;
	double checkBalance(long account_number) throws InvalidAccountException, SQLException;
	void transfer(long from_account_number, long to_account_number, double amount) throws IllegalArgumentException, InvalidAccountException, InsufficientBalanceException, SQLException;
	List<Transaction> getTransactionHistory(long account_number) throws InvalidAccountException, SQLException;
}
