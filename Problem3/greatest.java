import java.util.Scanner;

public class greatest {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for(int i = 0; i<n; i++){
            arr[i] = in.nextInt();
        }

        int max = arr[0];
        for(int i = 1; i<n; i++){
            if(arr[i] > max) max = arr[i];
        }
        System.out.println("The greatest number is: " + max);
        in.close();
    }
}
