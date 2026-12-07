// Practice Problem 08(c)
import java.util.Scanner;

public class cgpa {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int students = 5, subjects = 5;

        double[] credits = new double[subjects];
        double[][] gradePoints = new double[students][subjects];   // 2D array

        System.out.println("Enter credits of the " + subjects + " subjects:");
        for(int j = 0; j<subjects; j++){
            credits[j] = in.nextDouble();
        }

        for(int i = 0; i<students; i++){
            System.out.println("Enter grade points of student " + (i+1) + " for " + subjects + " subjects:");
            for(int j = 0; j<subjects; j++){
                gradePoints[i][j] = in.nextDouble();
            }
        }

        double totalCredits = 0;
        for(int j = 0; j<subjects; j++) totalCredits += credits[j];

        System.out.println();
        for(int i = 0; i<students; i++){
            double sum = 0;
            for(int j = 0; j<subjects; j++){
                sum += gradePoints[i][j] * credits[j];
            }
            System.out.printf("Student %d CGPA: %.2f%n", i+1, sum / totalCredits);
        }
        in.close();
    }
}
