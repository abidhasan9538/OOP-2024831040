import java.util.Scanner;

public class reverseSeries {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for(int i = 0; i<n; i++){
            arr[i] = in.nextInt();
        }

        // swap from both ends
        for(int i = 0, j = n - 1; i<j; i++, j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        System.out.print("Reversed series: ");
        for(int i = 0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        in.close();
    }
}
