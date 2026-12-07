import java.util.Scanner;

public class medal {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter letter grade (CGPA): ");
        double grade = in.nextDouble();
        System.out.print("Completed the semester? (yes/no): ");
        String completed = in.next();

        if(completed.equalsIgnoreCase("yes")){
            if(grade >= 3.5){
                System.out.println("Congratulations! You get a medal.");
            } else {
                System.out.println("Semester completed, but grade is below 3.5. No medal.");
            }
        } else {
            System.out.println("Semester not completed. No medal.");
        }
        in.close();
    }
}
