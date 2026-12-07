// Wallet App - Task#01 (procedural version)
public class walletProcedural {

    static double deposit(double balance, double amount){
        return balance + amount;
    }

    static double withdraw(double balance, double amount){
        if(amount > balance){
            System.out.println("Insufficient balance!");
            return balance;
        }
        return balance - amount;
    }

    public static void main(String[] args){
        double balance_1 = 500;
        double balance_2 = 200;

        balance_1 = deposit(balance_1, 150);
        System.out.println("Wallet 1 after deposit: " + balance_1);
        balance_1 = withdraw(balance_1, 100);
        System.out.println("Wallet 1 after withdraw: " + balance_1);

        balance_2 = deposit(balance_2, 50);
        System.out.println("Wallet 2 after deposit: " + balance_2);
        balance_2 = withdraw(balance_2, 1000);
        System.out.println("Wallet 2 after withdraw: " + balance_2);
    }
}
