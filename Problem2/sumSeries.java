import java.util.Scanner;

public class sumSeries {
    public static void main(String[] args){
        int n;
        Scanner in = new Scanner(System.in);
        n = in.nextInt();
        int sum = 0;
        for(int i = 1; i<=n; i++){
            sum+=i;
        }
        System.out.println("The sum of the first n number is: " + sum);
        in.close();
    }
}