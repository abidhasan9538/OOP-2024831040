import java.util.Scanner;

public class average{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("How many values? ");
        int n = in.nextInt();
        double[] arr = new double[n];
        System.out.println("Enter " + n + " values:");
        for(int i = 0; i<n; i++){
            arr[i] = in.nextDouble();
        }

        double sum = 0;
        for(int i = 0; i<n; i++){
            sum += arr[i];
        }
        System.out.println("The average is: " + (sum / n));
        in.close();
    }
}
