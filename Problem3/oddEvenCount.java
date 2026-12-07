import java.util.Scanner;

public class oddEvenCount {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for(int i = 0; i<n; i++){
            arr[i] = in.nextInt();
        }

        int odd = 0, even = 0;
        for(int i = 0; i<n; i++){
            if(arr[i] % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Odd numbers: " + odd);
        System.out.println("Even numbers: " + even);
        in.close();
    }
}
