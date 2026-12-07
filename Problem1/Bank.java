class BankAccount {

    // Instance variables
    private String accountNumber;
    private String ownerName;
    private double balance;

    // Static variable: shared by all accounts
    private static int accountCount = 0;

    // Final constant
    public static final String BANK_NAME = "SUST Bank";

    // Default constructor
    BankAccount() {
        this("UNKNOWN", "Unknown", 0.0);
    }

    // Constructor with account number and owner
    BankAccount(String accountNumber, String ownerName) {
        this(accountNumber, ownerName, 0.0);
    }

    // Main constructor
    BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;

        accountCount++;
    }

    // Deposit method
    void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        this.balance += amount;

        System.out.println(
            amount + " deposited successfully."
        );
    }

    // Withdraw method
    void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (amount > this.balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        this.balance -= amount;

        System.out.println(
            amount + " withdrawn successfully."
        );
    }

    // Overloaded withdraw method
    void withdraw(double amount, double fee) {

        double total = amount + fee;

        if (total > this.balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        this.balance -= total;

        System.out.println(
            amount + " withdrawn with " + fee + " fee."
        );
    }

    // Display account information
    void display() {

        System.out.println("\n--- Account Information ---");
        System.out.println("Bank: " + BANK_NAME);
        System.out.println("Account: " + this.accountNumber);
        System.out.println("Owner: " + this.ownerName);
        System.out.println("Balance: " + this.balance);
    }

    // Static method
    static int getAccountCount() {
        return accountCount;
    }
}


public class Bank {

    public static void main(String[] args) {

        BankAccount a1 =
            new BankAccount("ACC001", "Rahim", 5000);

        BankAccount a2 =
            new BankAccount("ACC002", "Karim");

        a1.deposit(2000);

        a1.withdraw(1000);

        // Calls overloaded withdraw()
        a1.withdraw(500, 50);

        a1.display();
        a2.display();

        System.out.println(
            "\nTotal accounts: " +
            BankAccount.getAccountCount()
        );
    }
}