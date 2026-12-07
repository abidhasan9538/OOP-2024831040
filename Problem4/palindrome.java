import java.util.Scanner;

public class palindrome {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = in.nextLine().toLowerCase();

        boolean isPalindrome = true;
        for(int i = 0, j = s.length() - 1; i<j; i++, j--){
            if(s.charAt(i) != s.charAt(j)){
                isPalindrome = false;
                break;
            }
        }

        if(isPalindrome) System.out.println("It is a palindrome");
        else System.out.println("It is not a palindrome");
        in.close();
    }
}
