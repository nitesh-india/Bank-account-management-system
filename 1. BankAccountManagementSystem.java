import java.util.ArrayList;
import java.util.Scanner;

// Parent Class
abstract class BankAccount {

    private int accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    BankAccount(int accountNumber, String accountHolderName, double bal-ance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Getter Methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Abstract Method for Polymorphism
    public abstract String getAccountType();

    // Deposit Money
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero."
            );
        }

        balance += amount;
        System.out.println("Money deposited successfully.");
    }

    // Withdraw Money
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {
            throw new IllegalStateException(
                "Insufficient account balance."
            );
        }

        balance -= amount;
        System.out.println("Money withdrawn successfully.");
    }

    // Display Account Details
    public void displayAccountDetails() {
        System.out.println("--------------------------------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Account Balance: Rs. " + balance);
        System.out.println("--------------------------------");
    }
}

// Child Class: Savings Account
class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}

// Child Class: Current Account
class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
}

// Main Class
public class BankAccountManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<BankAccount> accounts = new ArrayList<>();

    // Find Account Using Account Number
    public static BankAccount findAccount(int accountNumber) {

        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    // Create New Account
    public static void createAccount() {

        try {
            System.out.print("Enter Account Number: ");
            int accountNumber = Integer.parseInt(sc.nextLine());

            if (accountNumber <= 0) {
                throw new IllegalArgumentException(
                    "Account number must be positive."
                );
            }

            if (findAccount(accountNumber) != null) {
                System.out.println("Account number already exists.");
                return;
            }

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException(
                    "Account holder name cannot be empty."
                );
            }

            System.out.println("Select Account Type:");
            System.out.println("1. Savings Account");
            System.out.println("2. Current Account");
            System.out.print("Enter your choice: ");

            int type = Integer.parseInt(sc.nextLine());

            if (type != 1 && type != 2) {
                throw new IllegalArgumentException(
                    "Invalid account type."
                );
            }

            System.out.print("Enter Opening Balance: ");
            double balance = Double.parseDouble(sc.nextLine());

            if (!Double.isFinite(balance) || balance < 0) {
                throw new IllegalArgumentException(
                    "Invalid opening balance."
                );
            }

            BankAccount account;

            if (type == 1) {
                account = new SavingsAccount(
                    accountNumber, name, balance
                );
            } else {
                account = new CurrentAccount(
                    accountNumber, name, balance
                );
            }

            accounts.add(account);

            System.out.println("Bank account created successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric input.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display Account Details
    public static void displayAccount() {

        try {
            System.out.print("Enter Account Number: ");
            int accountNumber = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(accountNumber);

            if (account == null) {
                System.out.println("Account not found.");
            } else {
                account.displayAccountDetails();
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
        }
    }

    // Deposit Money
    public static void depositMoney() {

        try {
            System.out.print("Enter Account Number: ");
            int accountNumber = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(accountNumber);

            if (account == null) {
                System.out.println("Account not found.");
                return;
            }

            System.out.print("Enter Deposit Amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            account.deposit(amount);

            System.out.println("Updated Balance: Rs. "
                    + account.getBalance());

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Withdraw Money
    public static void withdrawMoney() {

        try {
            System.out.print("Enter Account Number: ");
            int accountNumber = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(accountNumber);

            if (account == null) {
                System.out.println("Account not found.");
                return;
            }

            System.out.print("Enter Withdrawal Amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            account.withdraw(amount);

            System.out.println("Remaining Balance: Rs. "
                    + account.getBalance());

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException |
                 IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    // Check Account Balance
    public static void checkBalance() {

        try {
            System.out.print("Enter Account Number: ");
            int accountNumber = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(accountNumber);

            if (account == null) {
                System.out.println("Account not found.");
            } else {
                System.out.println("Account Holder: "
                        + account.getAccountHolderName());

                System.out.println("Account Type: "
                        + account.getAccountType());

                System.out.println("Available Balance: Rs. "
                        + account.getBalance());
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
        }
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println(" BANK ACCOUNT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create New Bank Account");
            System.out.println("2. Display Account Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Account Balance");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        createAccount();
                        break;

                    case 2:
                        displayAccount();
                        break;

                    case 3:
                        depositMoney();
                        break;

                    case 4:
                        withdrawMoney();
                        break;

                    case 5:
                        checkBalance();
                        break;

                    case 6:
                        System.out.println(
                            "Thank you for using Bank Account Management System."
                        );
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu choice.");
            }
        }
    }
}
