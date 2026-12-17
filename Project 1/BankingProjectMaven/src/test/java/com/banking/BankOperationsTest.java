
package com.banking;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import src.com.banking.exception.InsufficientBalanceException;
import src.com.banking.model.CurrentAccount;
import src.com.banking.model.SavingsAccount;
import src.com.banking.model.Transaction;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import src.com.banking.BankOperations;
import src.com.banking.database.DBConnection;
import src.com.banking.model.Customer;
import src.com.banking.model.Account;
import src.com.banking.exception.InvalidAccountException;

class BankOperationsTest {

    private MockedStatic<DBConnection> dbMock;

    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;

    private BankOperations bank;

    @BeforeEach
    void setUp() throws Exception {

        conn = mock(Connection.class);
        ps = mock(PreparedStatement.class);
        rs = mock(ResultSet.class);

        dbMock = mockStatic(DBConnection.class);

        dbMock.when(DBConnection::getConnection)
              .thenReturn(conn);

        when(conn.prepareStatement(anyString()))
              .thenReturn(ps);

        when(conn.prepareStatement(anyString(), anyInt()))
              .thenReturn(ps);

        when(ps.executeQuery()).thenReturn(rs);
        when(ps.executeUpdate()).thenReturn(1);

        when(ps.getGeneratedKeys()).thenReturn(rs);

        bank = new BankOperations();
    }

    @AfterEach
    void tearDown() {
        dbMock.close();
    }
    

	@Test
	void createCustomer_returnsCustomerWithGeneratedId() throws Exception {
	
	    // Arrange
	    when(rs.next()).thenReturn(true);
	    when(rs.getInt(1)).thenReturn(42);
	
	    // Act
	    Customer customer = bank.createCustomer(
	        "Ada",
	        "ada@example.com",
	        "6505551234"
	    );
	
	    // Assert
	    assertNotNull(customer);
	
	    assertEquals(42, customer.getCustomer_id());
	    assertEquals("Ada", customer.getCustomer_name());
	    assertEquals("ada@example.com", customer.getEmail());
	    assertEquals("6505551234", customer.getPhone());
	
	    verify(ps).setString(1, "Ada");
	    verify(ps).setString(2, "ada@example.com");
	    verify(ps).setString(3, "6505551234");
	
	    verify(ps).executeUpdate();
	    verify(ps).getGeneratedKeys();
	}



	@Test
	void createCustomer_throwsExceptionWhenNoGeneratedId()
	        throws Exception {
	
	    // Arrange
	    when(rs.next()).thenReturn(false);
	
	    // Act and Assert
	    assertThrows(SQLException.class, () -> {
	        bank.createCustomer(
	            "Ada",
	            "ada@example.com",
	            "6505551234"
	        );
	    });
	}

	// ---------- viewCustomer ----------

	@Test
	void viewCustomer_returnsCustomerWhenFound() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getInt("customer_id")).thenReturn(7);
		when(rs.getString("customer_name")).thenReturn("Grace");
		when(rs.getString("email")).thenReturn("grace@example.com");
		when(rs.getString("phone")).thenReturn("123456");

		Customer customer = bank.viewCustomer(7);

		assertNotNull(customer);
		assertEquals(7, customer.getCustomer_id());
		verify(ps).setInt(1, 7);
	}

	@Test
	void viewCustomer_returnsNullWhenNotFound() throws Exception {
		when(rs.next()).thenReturn(false);
		assertNull(bank.viewCustomer(999));
	}

	// ---------- createAccount ----------

	@Test
	void createAccount_returnsSavingsAccountForExistingCustomer() throws Exception {
		PreparedStatement customerPs = mock(PreparedStatement.class);
		PreparedStatement insertPs = mock(PreparedStatement.class);
		ResultSet customerRs = mock(ResultSet.class);

		when(conn.prepareStatement(startsWith("SELECT customer_id"))).thenReturn(customerPs);
		when(conn.prepareStatement(startsWith("INSERT INTO accounts"))).thenReturn(insertPs);
		when(customerPs.executeQuery()).thenReturn(customerRs);
		when(customerRs.next()).thenReturn(true);
		when(customerRs.getInt("customer_id")).thenReturn(11);
		when(customerRs.getString("customer_name")).thenReturn("Lin");
		when(customerRs.getString("email")).thenReturn("lin@example.com");
		when(customerRs.getString("phone")).thenReturn("5550000");
		when(insertPs.executeUpdate()).thenReturn(1);

		Account account = bank.createAccount(11, " savings ");

		assertTrue(account instanceof SavingsAccount);
		assertEquals(11, account.getCustomer_id());
		assertEquals(100.0, account.getMinBalance());
		verify(insertPs).setInt(2, 11);
		verify(insertPs).setString(3, "SAVINGS");
	}

	@Test
	void createAccount_rejectsUnknownCustomer() throws Exception {
		PreparedStatement customerPs = mock(PreparedStatement.class);
		ResultSet customerRs = mock(ResultSet.class);
		when(conn.prepareStatement(startsWith("SELECT customer_id"))).thenReturn(customerPs);
		when(customerPs.executeQuery()).thenReturn(customerRs);
		when(customerRs.next()).thenReturn(false);

		assertThrows(IllegalArgumentException.class,
				() -> bank.createAccount(999, "SAVINGS"));
	}

	@Test
	void createAccount_rejectsInvalidType() throws Exception {
		PreparedStatement customerPs = mock(PreparedStatement.class);
		ResultSet customerRs = mock(ResultSet.class);
		when(conn.prepareStatement(startsWith("SELECT customer_id"))).thenReturn(customerPs);
		when(customerPs.executeQuery()).thenReturn(customerRs);
		when(customerRs.next()).thenReturn(true);
		when(customerRs.getInt("customer_id")).thenReturn(11);
		when(customerRs.getString("customer_name")).thenReturn("Lin");
		when(customerRs.getString("email")).thenReturn("lin@example.com");
		when(customerRs.getString("phone")).thenReturn("5550000");

		assertThrows(IllegalArgumentException.class,
				() -> bank.createAccount(11, "BUSINESS"));
	}

	// ---------- viewAccount / checkBalance ----------

	@Test
	void viewAccount_returnsSavingsAccount() throws Exception {
		LocalDate created = LocalDate.of(2026, 1, 15);
		when(rs.next()).thenReturn(true);
		when(rs.getString("account_type")).thenReturn("SAVINGS");
		when(rs.getLong("account_number")).thenReturn(1001L);
		when(rs.getInt("customer_id")).thenReturn(5);
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("250.75"));
		when(rs.getDate("created_date")).thenReturn(Date.valueOf(created));

		Account account = bank.viewAccount(1001L);

		assertTrue(account instanceof SavingsAccount);
		assertEquals(250.75, account.getBalance());
		assertEquals(created, account.getDate());
	}

	@Test
	void viewAccount_returnsCurrentAccount() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getString("account_type")).thenReturn("CURRENT");
		when(rs.getLong("account_number")).thenReturn(1002L);
		when(rs.getInt("customer_id")).thenReturn(6);
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("300.00"));
		when(rs.getDate("created_date")).thenReturn(Date.valueOf("2026-01-01"));

		assertTrue(bank.viewAccount(1002L) instanceof CurrentAccount);
	}

	@Test
	void viewAccount_throwsForMissingAccount() throws Exception {
		when(rs.next()).thenReturn(false);
		assertThrows(InvalidAccountException.class,
				() -> bank.viewAccount(9999L));
	}

	@Test
	void checkBalance_returnsAccountBalance() throws Exception {
		when(rs.next()).thenReturn(true);
		when(rs.getString("account_type")).thenReturn("CURRENT");
		when(rs.getLong("account_number")).thenReturn(1001L);
		when(rs.getInt("customer_id")).thenReturn(5);
		when(rs.getBigDecimal("balance")).thenReturn(new BigDecimal("875.25"));
		when(rs.getDate("created_date")).thenReturn(Date.valueOf("2026-01-01"));

		assertEquals(875.25, bank.checkBalance(1001L));
	}

	@Test
	void checkBalance_throwsForMissingAccount() throws Exception {
		when(rs.next()).thenReturn(false);
		assertThrows(InvalidAccountException.class,
				() -> bank.checkBalance(404L));
	}

	// ---------- deposit ----------

	private void configureDepositAccount(double balance, String type) throws Exception {
		PreparedStatement accountPs = mock(PreparedStatement.class);
		ResultSet accountRs = mock(ResultSet.class);
		when(conn.prepareStatement(startsWith("SELECT account_number"))).thenReturn(accountPs);
		when(accountPs.executeQuery()).thenReturn(accountRs);
		when(accountRs.next()).thenReturn(true);
		when(accountRs.getString("account_type")).thenReturn(type);
		when(accountRs.getLong("account_number")).thenReturn(1001L);
		when(accountRs.getInt("customer_id")).thenReturn(5);
		when(accountRs.getBigDecimal("balance")).thenReturn(BigDecimal.valueOf(balance));
		when(accountRs.getDate("created_date")).thenReturn(Date.valueOf("2026-01-01"));
	}

	@Test
	void deposit_commitsPositiveAmount() throws Exception {
		configureDepositAccount(500.0, "CURRENT");
		PreparedStatement updatePs = mock(PreparedStatement.class);
		PreparedStatement txPs = mock(PreparedStatement.class);
		when(conn.prepareStatement(startsWith("UPDATE accounts SET balance = balance +"))).thenReturn(updatePs);
		when(conn.prepareStatement(startsWith("INSERT INTO transactions"))).thenReturn(txPs);
		when(updatePs.executeUpdate()).thenReturn(1);
		when(txPs.executeUpdate()).thenReturn(1);

		bank.deposit(1001L, 125.50);

		verify(conn).setAutoCommit(false);
		verify(updatePs).setBigDecimal(eq(1), eq(BigDecimal.valueOf(125.50)));
		verify(txPs).setNull(eq(4), eq(Types.VARCHAR));
		verify(conn).commit();
	}

	@Test
	void deposit_rejectsZeroOrNegativeAmount() throws Exception {
		configureDepositAccount(500.0, "CURRENT");
		assertThrows(IllegalArgumentException.class, () -> bank.deposit(1001L, 0.0));
		assertThrows(IllegalArgumentException.class, () -> bank.deposit(1001L, -25.0));
	}

	@Test
	void deposit_rollsBackWhenUpdateFails() throws Exception {
		configureDepositAccount(500.0, "CURRENT");
		PreparedStatement updatePs = mock(PreparedStatement.class);
		PreparedStatement txPs = mock(PreparedStatement.class);
		when(conn.prepareStatement(startsWith("UPDATE accounts SET balance = balance +"))).thenReturn(updatePs);
		when(conn.prepareStatement(startsWith("INSERT INTO transactions"))).thenReturn(txPs);
		when(updatePs.executeUpdate()).thenReturn(0);

		assertThrows(InvalidAccountException.class, () -> bank.deposit(1001L, 50.0));
		verify(conn).rollback();
	}

	// ---------- withdraw ----------

	@Test
	void withdraw_commitsValidAmount() throws Exception {
		configureDepositAccount(500.0, "SAVINGS");
		PreparedStatement updatePs = mock(PreparedStatement.class);
		PreparedStatement txPs = mock(PreparedStatement.class);
		when(conn.prepareStatement(startsWith("UPDATE accounts SET balance = balance -"))).thenReturn(updatePs);
		when(conn.prepareStatement(startsWith("INSERT INTO transactions"))).thenReturn(txPs);
		when(updatePs.executeUpdate()).thenReturn(1);
		when(txPs.executeUpdate()).thenReturn(1);

		bank.withdraw(1001L, 200.0);

		verify(updatePs).setBigDecimal(eq(4), eq(BigDecimal.valueOf(100.0)));
		verify(conn).commit();
	}

	@Test
	void withdraw_rejectsAmountBelowMinimumBalance() throws Exception {
		configureDepositAccount(150.0, "SAVINGS");
		assertThrows(InsufficientBalanceException.class,
				() -> bank.withdraw(1001L, 51.0));
	}

	@Test
	void withdraw_rejectsZeroOrNegativeAmount() throws Exception {
		configureDepositAccount(500.0, "CURRENT");
		assertThrows(IllegalArgumentException.class, () -> bank.withdraw(1001L, 0.0));
		assertThrows(IllegalArgumentException.class, () -> bank.withdraw(1001L, -10.0));
	}

	// ---------- transfer ----------

	@Test
	void transfer_commitsValidTransfer() throws Exception {
		PreparedStatement accountPs = mock(PreparedStatement.class);
		PreparedStatement debitPs = mock(PreparedStatement.class);
		PreparedStatement creditPs = mock(PreparedStatement.class);
		PreparedStatement txPs = mock(PreparedStatement.class);
		ResultSet fromRs = mock(ResultSet.class);
		ResultSet toRs = mock(ResultSet.class);

		when(conn.prepareStatement(startsWith("SELECT account_number"))).thenReturn(accountPs);
		when(accountPs.executeQuery()).thenReturn(fromRs, toRs);
		when(fromRs.next()).thenReturn(true);
		when(fromRs.getString("account_type")).thenReturn("SAVINGS");
		when(fromRs.getLong("account_number")).thenReturn(1001L);
		when(fromRs.getInt("customer_id")).thenReturn(1);
		when(fromRs.getBigDecimal("balance")).thenReturn(BigDecimal.valueOf(500.0));
		when(fromRs.getDate("created_date")).thenReturn(Date.valueOf("2026-01-01"));
		when(toRs.next()).thenReturn(true);
		when(toRs.getString("account_type")).thenReturn("CURRENT");
		when(toRs.getLong("account_number")).thenReturn(1002L);
		when(toRs.getInt("customer_id")).thenReturn(2);
		when(toRs.getBigDecimal("balance")).thenReturn(BigDecimal.valueOf(200.0));
		when(toRs.getDate("created_date")).thenReturn(Date.valueOf("2026-01-01"));

		when(conn.prepareStatement(startsWith("UPDATE accounts SET balance = balance -"))).thenReturn(debitPs);
		when(conn.prepareStatement(startsWith("UPDATE accounts SET balance = balance +"))).thenReturn(creditPs);
		when(conn.prepareStatement(startsWith("INSERT INTO transactions"))).thenReturn(txPs);
		when(debitPs.executeUpdate()).thenReturn(1);
		when(creditPs.executeUpdate()).thenReturn(1);
		when(txPs.executeUpdate()).thenReturn(1);

		bank.transfer(1001L, 1002L, 150.0);

		verify(conn).commit();
		verify(debitPs).setLong(2, 1001L);
	}

	@Test
	void transfer_rejectsSameAccount() {
		assertThrows(IllegalArgumentException.class,
				() -> bank.transfer(1001L, 1001L, 50.0));
	}

	@Test
	void transfer_rejectsZeroOrNegativeAmount() {
		assertThrows(IllegalArgumentException.class,
				() -> bank.transfer(1001L, 1002L, 0.0));
		assertThrows(IllegalArgumentException.class,
				() -> bank.transfer(1001L, 1002L, -1.0));
	}

	@Test
	void transfer_rejectsInsufficientBalance() throws Exception {
		PreparedStatement accountPs = mock(PreparedStatement.class);
		ResultSet rsFrom = mock(ResultSet.class);
		ResultSet rsTo = mock(ResultSet.class);
		when(conn.prepareStatement(startsWith("SELECT account_number"))).thenReturn(accountPs);
		when(accountPs.executeQuery()).thenReturn(rsFrom, rsTo);
		when(rsFrom.next()).thenReturn(true);
		when(rsFrom.getString("account_type")).thenReturn("SAVINGS");
		when(rsFrom.getLong("account_number")).thenReturn(1001L);
		when(rsFrom.getInt("customer_id")).thenReturn(1);
		when(rsFrom.getBigDecimal("balance")).thenReturn(BigDecimal.valueOf(120.0));
		when(rsFrom.getDate("created_date")).thenReturn(Date.valueOf("2026-01-01"));
		when(rsTo.next()).thenReturn(true);
		when(rsTo.getString("account_type")).thenReturn("CURRENT");
		when(rsTo.getLong("account_number")).thenReturn(1002L);
		when(rsTo.getInt("customer_id")).thenReturn(2);
		when(rsTo.getBigDecimal("balance")).thenReturn(BigDecimal.valueOf(200.0));
		when(rsTo.getDate("created_date")).thenReturn(Date.valueOf("2026-01-01"));

		assertThrows(InsufficientBalanceException.class,
				() -> bank.transfer(1001L, 1002L, 30.0));
	}

	// ---------- getTransactionHistory ----------

	@Test
	void getTransactionHistory_returnsTransactions() throws Exception {
		configureDepositAccount(500.0, "CURRENT");
		PreparedStatement historyPs = mock(PreparedStatement.class);
		ResultSet historyRs = mock(ResultSet.class);
		LocalDateTime date = LocalDateTime.of(2026, 2, 1, 10, 30);

		when(conn.prepareStatement(startsWith("SELECT transaction_id"))).thenReturn(historyPs);
		when(historyPs.executeQuery()).thenReturn(historyRs);
		when(historyRs.next()).thenReturn(true, false);
		when(historyRs.getInt("transaction_id")).thenReturn(9);
		when(historyRs.getLong("account_number")).thenReturn(1001L);
		when(historyRs.getString("transaction_type")).thenReturn("DEPOSIT");
		when(historyRs.getBigDecimal("amount")).thenReturn(new BigDecimal("75.50"));
		when(historyRs.getString("transaction_ref")).thenReturn("TRF-ABC123");
		when(historyRs.getTimestamp("transaction_date")).thenReturn(Timestamp.valueOf(date));

		List<Transaction> transactions = bank.getTransactionHistory(1001L);

		assertEquals(1, transactions.size());
		assertEquals(9, transactions.get(0).getTransaction_id());
		assertEquals(75.50, transactions.get(0).getAmount());
	}

	@Test
	void getTransactionHistory_returnsEmptyList() throws Exception {
		configureDepositAccount(500.0, "CURRENT");
		PreparedStatement historyPs = mock(PreparedStatement.class);
		ResultSet historyRs = mock(ResultSet.class);
		when(conn.prepareStatement(startsWith("SELECT transaction_id"))).thenReturn(historyPs);
		when(historyPs.executeQuery()).thenReturn(historyRs);
		when(historyRs.next()).thenReturn(false);

		List<Transaction> transactions = bank.getTransactionHistory(1001L);

		assertNotNull(transactions);
		assertTrue(transactions.isEmpty());
	}

	@Test
	void getTransactionHistory_throwsForMissingAccount() throws Exception {
		PreparedStatement accountPs = mock(PreparedStatement.class);
		ResultSet accountRs = mock(ResultSet.class);
		when(conn.prepareStatement(startsWith("SELECT account_number"))).thenReturn(accountPs);
		when(accountPs.executeQuery()).thenReturn(accountRs);
		when(accountRs.next()).thenReturn(false);

		assertThrows(InvalidAccountException.class,
				() -> bank.getTransactionHistory(404L));
	}

}
