// Wallet App - Task#02 to Task#05
class Wallet {
    private static int counter = 0;      // Task#03: used to generate ids

    private final int id;                // Task#03: unique, unchangeable id
    private double balance;              // Task#02: private attribute
    private String lastWithdrawMode = "NONE"; // Task#04

    // Task#03: default initial balance 0
    Wallet(){
        this(0);
    }

    // Task#03: given initial balance
    Wallet(double balance){
        counter++;
        this.id = counter;
        this.balance = balance;
    }

    int getId(){
        return this.id;
    }

    double getBalance(){
        return this.balance;
    }

    String getLastWithdrawMode(){
        return this.lastWithdrawMode;
    }

    void deposit(double amount){
        if(amount <= 0){
            System.out.println("Deposit amount must be positive.");
            return;
        }
        this.balance += amount;
    }

    // Task#04: normal withdrawal
    void withdraw(double amount){
        withdraw(amount, "NORMAL");
    }

    // Task#04: withdrawal with mode ("ATM" or "ONLINE")
    void withdraw(double amount, String mode){
        if(amount <= 0){
            System.out.println("Withdraw amount must be positive.");
            return;
        }
        if(amount > this.balance){
            System.out.println("Wallet " + this.id + ": Insufficient balance!");
            return;
        }
        this.balance -= amount;
        this.lastWithdrawMode = mode;
    }

    void display(){
        System.out.println("Wallet " + this.id + " -> Balance: " + this.balance + ", Last withdraw mode: " + this.lastWithdrawMode);
    }
}

public class walletApp {

    // Task#05: utility method that gets a reference of a wallet
    static void addBonus(Wallet w, double amount){
        w.deposit(amount);   // changes the real object, because w points to it
    }

    // Task#05: try to swap two wallet references
    static void swap(Wallet a, Wallet b){
        Wallet temp = a;
        a = b;
        b = temp;
        System.out.println("Inside swap: a = Wallet " + a.getId() + ", b = Wallet " + b.getId());
    }

    public static void main(String[] args){
        Wallet w1 = new Wallet();       // balance 0
        Wallet w2 = new Wallet(500);    // balance 500

        w1.deposit(300);
        w1.withdraw(100);
        w2.withdraw(200, "ATM");
        w2.withdraw(50, "ONLINE");
        w2.withdraw(5000, "ATM");       // insufficient

        w1.display();
        w2.display();

        System.out.println("\nAdding bonus of 100 to Wallet " + w1.getId());
        addBonus(w1, 100);
        w1.display();

        System.out.println("\nTrying to swap w1 and w2...");
        swap(w1, w2);
        System.out.println("In main: w1 = Wallet " + w1.getId() + ", w2 = Wallet " + w2.getId());
        System.out.println("Swap did not work in main, because Java passes references by value.");
    }
}
