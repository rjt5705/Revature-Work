
package src.com.banking;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import src.com.banking.utility.InputUtility;
import src.com.banking.exception.InvalidAccountException;
import src.com.banking.exception.InsufficientBalanceException;
import src.com.banking.model.Account;
import src.com.banking.model.Customer;
import src.com.banking.model.Transaction;

public class Main {
	private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static final BankOperations op = new BankOperations();

    public static void main(String[] args) {
		LOGGER.info("Banking application started");

        while (true) {
            printUI();

            try {
                int select = InputUtility.getInt("Select your operation: ");
				LOGGER.info("Selected menu option {}", select);

                switch (select) {
                    case 1:
                        doCreateCustomer();
                        break;
                    case 2:
                        doCreateAccount();
                        break;
                    case 3:
                        doViewCustomer();
                        break;
                    case 4:
                        doDeposit();
                        break;
                    case 5:
                        doWithdraw();
                        break;
                    case 6:
                        doBalance();
                        break;
                    case 7:
                        doTransfer();
                        break;
                    case 8:
                        doTransactionHistory();
                        break;
                    case 9:
                        LOGGER.info("Banking application exiting");
                        System.out.println("Thank you.");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Unknown Option.");
                }

            } catch (Exception e) {
				LOGGER.warn("Menu operation failed");
                System.out.println("Operation failed: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private static void printUI() {
        System.out.println("Please Select Your Operation");
        System.out.println("1. Create Customer");
        System.out.println("2. Create Bank Account");
        System.out.println("3. View Customer Details");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Check Account Balance");
        System.out.println("7. Transfer Money");
        System.out.println("8. View Transaction History");
        System.out.println("9. Quit");
    }

    private static void doCreateCustomer() throws Exception {

        String name = InputUtility.getString("Enter Name: ");
        String email = InputUtility.getString("Enter email: ");
        String phone = InputUtility.getString("Enter phone: ");

        Customer c = op.createCustomer(name, email, phone);

        if (c != null) {
            System.out.println("Customer successfully created!");
            System.out.println("Customer ID: " + c.getCustomer_id());
            System.out.println("Name: " + c.getCustomer_name());
            System.out.println("Email: " + c.getEmail());
            System.out.println("Phone: " + c.getPhone());
        }
    }

    private static void doCreateAccount() throws Exception {
        int customerId = InputUtility.getInt("Enter customer ID: ");
        String type = InputUtility.getString(
                "Enter account type (SAVINGS / CURRENT): ");

        Account a = op.createAccount(customerId, type);

        if (a != null) {
            System.out.println("Account successfully created!");
            System.out.println("Account Number: " + a.getAccount_number());
            System.out.println("Customer ID: " + a.getCustomer_id());
            System.out.println("Account Type: " + a.getAccount_type());
            System.out.println("Balance: " + a.getBalance());
            System.out.println("Minimum Balance: " + a.getMinBalance());
        }
    }

    private static void doViewCustomer() throws Exception {
        int id = InputUtility.getInt("Enter customer ID: ");
        Customer c = op.viewCustomer(id);
        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Customer Details");
        System.out.println("Customer ID: " + c.getCustomer_id());
        System.out.println("Name: " + c.getCustomer_name());
        System.out.println("Email: " + c.getEmail());
        System.out.println("Phone: " + c.getPhone());
    }

    private static void doDeposit() throws Exception {

        long accountNumber = InputUtility.getLong("Enter account number: ");
        double amount = InputUtility.getDouble("Enter amount: ");

        op.deposit(accountNumber, amount);

        System.out.println("Deposit completed.");
    }

    private static void doWithdraw() throws Exception {

        long accountNumber = InputUtility.getLong("Enter account number: ");
        double amount = InputUtility.getDouble("Enter amount: ");

        op.withdraw(accountNumber, amount);

        System.out.println("Withdrawal completed.");
    }

    private static void doBalance() throws Exception {

        long accountNumber = InputUtility.getLong("Enter account number: ");

        double balance = op.checkBalance(accountNumber);

        System.out.println("Current Balance: " + balance);
    }

    private static void doTransfer() throws Exception {

        long fromAccount = InputUtility.getLong(
                "Enter sender account number: ");

        long toAccount = InputUtility.getLong(
                "Enter receiver account number: ");

        double amount = InputUtility.getDouble("Enter transfer amount: ");

        op.transfer(fromAccount, toAccount, amount);

        System.out.println("Transfer completed.");
    }

    private static void doTransactionHistory() throws Exception {

        long accountNumber = InputUtility.getLong("Enter account number: ");

        List<Transaction> transactions =
                op.getTransactionHistory(accountNumber);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("Transaction History");
        System.out.println("--------------------------------");

        transactions.forEach(t -> System.out.println(t));

        System.out.println("--------------------------------");
    }
}
