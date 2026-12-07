class Wallet {

    
    private int balance;
    private final int id;
    private static int counter = 0;


    
    Wallet() {

        counter++;

        this.id = counter;
        this.balance = 0;
    }


    
    Wallet(int balance) {

        counter++;

        this.id = counter;
        this.balance = balance;
    }


    
    public void deposit(int amount) {

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        this.balance += amount;
    }



    public void withdraw(int amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (amount > this.balance) {
            System.out.println(
                "Insufficient balance."
            );
            return;
        }

        this.balance -= amount;
    }


    
    public int getBalance() {
        return this.balance;
    }


    
    public int getId() {
        return this.id;
    }
}


public class Main {

    public static void main(String[] args) {

        
        Wallet wallet1 = new Wallet();

        
        Wallet wallet2 = new Wallet(1000);

        
        Wallet wallet3 = new Wallet(500);


        
        wallet1.deposit(500);
        wallet2.withdraw(200);
        wallet3.deposit(300);


       
        System.out.println(
            "Wallet 1 ID: " + wallet1.getId());

        System.out.println(
            "Wallet 1 Balance: " + wallet1.getBalance());


        System.out.println(
            "Wallet 2 ID: " + wallet2.getId());

        System.out.println(
            "Wallet 2 Balance: " + wallet2.getBalance());


        System.out.println(
            "Wallet 3 ID: " + wallet3.getId());

        System.out.println(
            "Wallet 3 Balance: " + wallet3.getBalance());
    }
}