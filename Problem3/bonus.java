import java.util.Scanner;

public class bonus {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter percentage of target sales reached: ");
        double sales = in.nextDouble();
        System.out.print("Enter attendance percentage: ");
        double attendance = in.nextDouble();

        int bonus;
        if(sales >= 95 && attendance >= 100){
            bonus = 60;
        } else if(sales >= 95 && attendance >= 90){
            bonus = 40;
        } else if(sales >= 80 && attendance >= 100){
            bonus = 40;
        } else if(sales >= 80 && attendance >= 90){
            bonus = 20;
        } else {
            bonus = 5;
        }
        System.out.println("Bonus: " + bonus + "%");
        in.close();
    }
}
