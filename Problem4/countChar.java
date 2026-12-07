import java.util.Scanner;

public class countChar {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = in.nextLine();
        System.out.print("Enter the character to count: ");
        char c = in.next().charAt(0);

        int count = 0;
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) == c) count++;
        }
        System.out.println("'" + c + "' occurs " + count + " time(s)");
        in.close();
    }
}
