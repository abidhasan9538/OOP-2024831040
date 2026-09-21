import java.util.Scanner;

public class printSeries {
    public static void main(String[] args){
        int n;
        Scanner in = new Scanner(System.in);
        n = in.nextInt();
        for(int i = 1; i<=n; i++){
            System.out.println(i);
        }
        in.close();
    }

}
