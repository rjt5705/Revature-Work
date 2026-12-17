package src.com.banking;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.Date;
import java.util.List;
import java.sql.Statement;

import src.com.banking.database.DBConnection;
import src.com.banking.exception.InsufficientBalanceException;
import src.com.banking.exception.InvalidAccountException;
import src.com.banking.model.Account;
import src.com.banking.model.CurrentAccount;
import src.com.banking.model.Customer;
import src.com.banking.model.SavingsAccount;
import src.com.banking.model.Transaction;
import src.com.banking.operations.BankingOperations;
import src.com.banking.utility.AccountNumberGenerator;
import src.com.banking.utility.ValidationUtility;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class BankOperations implements BankingOperations {
	private static final Logger LOGGER = LoggerFactory.getLogger(BankOperations.class);

	private static String maskAccount(long accountNumber) {
		String value = Long.toString(accountNumber);
		return value.length() <= 4 ? "****" : "****" + value.substring(value.length() - 4);
	}

	@Override
	public Customer createCustomer(String customer_name, String email, String phone) throws IllegalArgumentException, SQLException {	
		String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";
		try (
			Connection conn = DBConnection.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);		
		) {
			if(!ValidationUtility.isValidEmail(email)) throw new IllegalArgumentException("Invalid Email Address");	
			if(!ValidationUtility.isValidPhone(phone)) throw new IllegalArgumentException("Invalid Phone Number");	
			
			stmt.setString(1, customer_name);
			stmt.setString(2, email);
			stmt.setString(3, phone);
			
			int rowsAffected = stmt.executeUpdate();
			if (rowsAffected != 1) {
			    throw new SQLException("Failed to create customer.");
			} else {
				try (ResultSet keys = stmt.getGeneratedKeys()) {
                    if (keys.next()) {
						int customerId = keys.getInt(1);
						LOGGER.info("Customer created successfully (customerId={})", customerId);
						System.out.println("Customer created successfully!");
						return new Customer(customerId, customer_name, email, phone);
					}
                }
				throw new SQLException("Customer created, but generated ID was not returned.");
			}	
		} catch (SQLException e) {
			LOGGER.error("Unable to create customer", e);
			throw e;
		}
	}

	@Override
	public Account createAccount(int customer_id, String accountType) throws SQLException, InvalidAccountException {
		//Check if customer exists
		 String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, created_date) VALUES (?,?, ?, ?, ?)";
		 try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);		
			) {
			 Customer customer = viewCustomer(customer_id); //Check customer exists
			 if(customer == null)  throw new IllegalArgumentException("Customer does not exist.");	
			 
			 //Check if Current or Savings
			 accountType = accountType.trim().toUpperCase();
			 if (!accountType.equals("SAVINGS") && !accountType.equals("CURRENT")) {
			     throw new IllegalArgumentException("Invalid account type.");
			 }
	        
			 long account_number = AccountNumberGenerator.generateAccountNumber();
			 LocalDate now = LocalDate.now();
			
			 stmt.setLong(1, account_number);
			 stmt.setInt(2, customer_id);
			 stmt.setString(3, accountType); //Handle Current or Savings
			 stmt.setBigDecimal(4, BigDecimal.ZERO);
			 stmt.setDate(5, Date.valueOf(now));
			 
			 int rowsAffected = stmt.executeUpdate();

			 if(rowsAffected != 1) {
				 throw new SQLException("Failed to create account.");
			 }
			 LOGGER.info("{} account created successfully for customerId={} (account={})", accountType, customer_id, maskAccount(account_number));
			 return (accountType.toUpperCase().equals("SAVINGS")) ? 
					 new SavingsAccount(account_number ,customer_id, 0, now) : 
					 new CurrentAccount(account_number, customer_id, 0, now);
			 
			 
		 } catch(SQLException e) {
			 LOGGER.error("Unable to create account for customerId={}", customer_id, e);
			 throw e;
		 }
	}

	@Override
	public Customer viewCustomer(int customer_id) throws SQLException {
		String sql = "SELECT customer_id, customer_name, email, phone FROM customers WHERE customer_id = ?";
		try (
				Connection conn = DBConnection.getConnection();
		        PreparedStatement stmt = conn.prepareStatement(sql);
    		) {
	            
	            stmt.setInt(1, customer_id);
	            
	            try (ResultSet rs = stmt.executeQuery()) {
	                if (rs.next()) {
									LOGGER.debug("Customer retrieved successfully (customerId={})", customer_id);
									return new Customer(rs.getInt("customer_id"), rs.getString("customer_name"), rs.getString("email"), rs.getString("phone"));
	                }
	            }
	        } catch (SQLException e) {
	            LOGGER.error("Unable to retrieve customer (customerId={})", customer_id, e);
	            throw e;
	        }
		return null;
	}

	@Override
	public Account viewAccount(long account_number) throws InvalidAccountException, SQLException {
		String sql = "SELECT account_number, customer_id, account_type, balance, created_date FROM accounts WHERE account_number = ?";
		try (
				Connection conn = DBConnection.getConnection();
		        PreparedStatement stmt = conn.prepareStatement(sql);
    		) {
			
			stmt.setLong(1, account_number);
			
			try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String type = rs.getString("account_type");
                    Account acc = type.equalsIgnoreCase("SAVINGS")
                            ? new SavingsAccount(rs.getLong("account_number"), rs.getInt("customer_id"), rs.getBigDecimal("balance").doubleValue(), rs.getDate("created_date").toLocalDate())
                            : new CurrentAccount(rs.getLong("account_number"), rs.getInt("customer_id"), rs.getBigDecimal("balance").doubleValue(), rs.getDate("created_date").toLocalDate());
					LOGGER.debug("Account retrieved successfully (account={})", maskAccount(account_number));
                    return acc;
                }
            }
		} catch (SQLException e) {
			LOGGER.error("Unable to retrieve account (account={})", maskAccount(account_number), e);
			throw e;
        }
	LOGGER.warn("Account not found (account={})", maskAccount(account_number));
		throw new InvalidAccountException("Account not found: " + account_number);
	}

	@Override
	public void deposit(long account_number, double amount) throws SQLException, InvalidAccountException, IllegalArgumentException{
		String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
		String transactionSql = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_ref, transaction_date) VALUES (?, ?, ?, ?, ?)";
		try (
				Connection conn = DBConnection.getConnection();
		        PreparedStatement stmt = conn.prepareStatement(sql);
				PreparedStatement transactionStmt = conn.prepareStatement(transactionSql);
				
    		) {
			
			viewAccount(account_number);
			
			if(amount <= 0) throw new IllegalArgumentException("Deposit amount must be greater than zero");
				
			conn.setAutoCommit(false);
			try {
				stmt.setBigDecimal(1, BigDecimal.valueOf(amount));
				stmt.setLong(2, account_number);
				if (stmt.executeUpdate() != 1) {
				    throw new InvalidAccountException("Account is not found.");
				}
				
				transactionStmt.setLong(1, account_number);
				transactionStmt.setString(2, "DEPOSIT");
				transactionStmt.setBigDecimal(3, BigDecimal.valueOf(amount));
				transactionStmt.setNull(4, java.sql.Types.VARCHAR);
				transactionStmt.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
	            transactionStmt.executeUpdate();
	            
	            conn.commit();
				LOGGER.info("Deposit completed successfully (account={})", maskAccount(account_number));
			} catch(SQLException | InvalidAccountException e) {
				conn.rollback();
				LOGGER.error("Deposit failed; transaction rolled back (account={})", maskAccount(account_number), e);
				throw e;
			}
        } catch (SQLException | InvalidAccountException e) {
	  LOGGER.error("Deposit operation failed (account={})", maskAccount(account_number), e);
        	throw e;
        }
		
	}

	@Override
	public void withdraw(long account_number, double amount) throws SQLException, InvalidAccountException, IllegalArgumentException, InsufficientBalanceException {
		//Check account exists and that amount doesnt exceed balance
		String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance - ? >= ?";
		String transactionSql = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_ref, transaction_date) VALUES (?, ?, ?, ?, ?)";
		
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				PreparedStatement transactionStmt = conn.prepareStatement(transactionSql);
			) {
			
				Account acc = viewAccount(account_number);
				double minBalance = acc.getMinBalance();
				if(amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
				if (acc.getBalance() - amount < acc.getMinBalance()) throw new InsufficientBalanceException("Insufficient balance. Minimum Balance: " + minBalance + " Available: " + acc.getBalance());
				
				// Start Transaction
				conn.setAutoCommit(false);
				try {
					stmt.setBigDecimal(1, BigDecimal.valueOf(amount));
					stmt.setLong(2, account_number);
					stmt.setBigDecimal(3, BigDecimal.valueOf(amount));
					stmt.setBigDecimal(4, BigDecimal.valueOf(minBalance));
					if (stmt.executeUpdate() != 1) throw new InsufficientBalanceException("Insufficient balance or minimum balance requirement not met.");

					// Record Transaction
					transactionStmt.setLong(1, account_number);
					transactionStmt.setString(2, "WITHDRAWAL");
					transactionStmt.setBigDecimal(3, BigDecimal.valueOf(amount));
					transactionStmt.setNull(4, java.sql.Types.VARCHAR); // Null reference for withdrawal
					transactionStmt.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
					transactionStmt.executeUpdate();

					conn.commit();
					LOGGER.info("Withdrawal completed successfully (account={})", maskAccount(account_number));
				} catch (SQLException | InsufficientBalanceException e) {
					conn.rollback();
					LOGGER.warn("Withdrawal failed; transaction rolled back (account={})", maskAccount(account_number), e);
					throw e;
				}
			} catch (SQLException e) {
				throw e;
			}
		
	}

	@Override
	public double checkBalance(long account_number) throws InvalidAccountException, SQLException {
	    Account acc = viewAccount(account_number);
	    LOGGER.debug("Balance retrieved successfully (account={})", maskAccount(account_number));
	    return acc.getBalance();
	}

	@Override
	public void transfer(long from_account_number, long to_account_number, double amount) throws IllegalArgumentException, InvalidAccountException, InsufficientBalanceException, SQLException {
		//Check both accounts exist, amount doesnt exceed balance
		
		String debitSql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance - ? >= ?";
		String creditSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
		String transactionSql = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_ref, transaction_date) VALUES (?, ?, ?, ?, ?)";
		
		if (from_account_number == to_account_number) throw new IllegalArgumentException("Sender and Reciever are the same account!");
		if(amount <= 0) throw new IllegalArgumentException("Amount must be greater than 0");
		
		Account fromAcc = viewAccount(from_account_number);
		Account toAcc = viewAccount(to_account_number);
		if (fromAcc == null || toAcc == null) throw new InvalidAccountException("Account not found");
		
		double minBalance = fromAcc.getMinBalance();
		if (fromAcc.getBalance() - amount < minBalance) throw new InsufficientBalanceException("Insufficient balance in sender account. Available: " + fromAcc.getBalance());
		
		
		String ref = "TRF-" + java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
		
		try (Connection conn = DBConnection.getConnection()) {
			// Start Transaction
			conn.setAutoCommit(false);

			try (
				PreparedStatement debitStmt = conn.prepareStatement(debitSql);
				PreparedStatement creditStmt = conn.prepareStatement(creditSql);
				PreparedStatement txStmt = conn.prepareStatement(transactionSql);
			) {
				// Sender
				debitStmt.setBigDecimal(1, BigDecimal.valueOf(amount));
				debitStmt.setLong(2, from_account_number);
				debitStmt.setBigDecimal(3, BigDecimal.valueOf(amount));
				debitStmt.setBigDecimal(4, BigDecimal.valueOf(minBalance));
				if (debitStmt.executeUpdate() != 1) {
					throw new InsufficientBalanceException("Failed to debit sender account.");
				}

				// Receiver
				creditStmt.setBigDecimal(1, BigDecimal.valueOf(amount));
				creditStmt.setLong(2, to_account_number);
				if (creditStmt.executeUpdate() != 1) {
					throw new RuntimeException("Failed to credit receiver account.");
				}

				// Record Transaction for Sender
				Timestamp now = Timestamp.valueOf(LocalDateTime.now());
				txStmt.setLong(1, from_account_number);
				txStmt.setString(2, "TRANSFER");
				txStmt.setBigDecimal(3, BigDecimal.valueOf(amount));
				txStmt.setString(4, ref);
				txStmt.setTimestamp(5, now);
				txStmt.executeUpdate();

				// Record Transaction for Receiver
				txStmt.setLong(1, to_account_number);
				txStmt.setString(2, "TRANSFER");
				txStmt.setBigDecimal(3, BigDecimal.valueOf(amount));
				txStmt.setString(4, ref);
				txStmt.setTimestamp(5, now);
				txStmt.executeUpdate();

				// Commit
				conn.commit();
				LOGGER.info("Transfer completed successfully (from={}, to={}, reference={})", maskAccount(from_account_number), maskAccount(to_account_number), ref);

			} catch (SQLException | RuntimeException | InsufficientBalanceException e) {
				conn.rollback(); // Undo everything if any step fails
				LOGGER.warn("Transfer failed; transaction rolled back (from={}, to={})", maskAccount(from_account_number), maskAccount(to_account_number), e);
				throw e;
			} finally {
				conn.setAutoCommit(true);
			}

		} catch (SQLException e) {
			LOGGER.error("Unable to complete transfer (from={}, to={})", maskAccount(from_account_number), maskAccount(to_account_number), e);
			throw e;
		}
		
	}

	@Override
	public List<Transaction> getTransactionHistory(long account_number) throws InvalidAccountException, SQLException {
		String sql = "SELECT transaction_id, account_number, transaction_type, amount, transaction_ref, transaction_date " +
	             "FROM transactions WHERE account_number = ? ORDER BY transaction_date DESC";
		viewAccount(account_number);
		List<Transaction> transactions = new java.util.ArrayList<>();
		
		try (
				Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
			) {
				stmt.setLong(1, account_number);
				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						Transaction t = new Transaction(rs.getInt("transaction_id"), 
								rs.getLong("account_number"), 
								rs.getString("transaction_type"), 
								rs.getBigDecimal("amount").doubleValue(), 
								rs.getString("transaction_ref"), 
								rs.getTimestamp("transaction_date").toLocalDateTime());
						transactions.add(t);
					}
				}
			} catch (SQLException e) {
				LOGGER.error("Unable to retrieve transaction history (account={})", maskAccount(account_number), e);
				throw e;
			}
			LOGGER.info("Retrieved {} transaction(s) (account={})", transactions.size(), maskAccount(account_number));
			return transactions;
	}
	
}
