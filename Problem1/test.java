class Student {

    // Instance variables
    private String name;
    private int id;
    private String department;

    // Static variable
    private static int studentCount = 0;

    // Static final constant
    public static final String UNIVERSITY = "SUST";

    // Default constructor
    Student() {
        this("Unknown", 0, "Undeclared");
    }

    // Constructor overloading
    Student(String name) {
        this(name, 0, "Undeclared");
    }

    // Constructor overloading
    Student(String name, int id) {
        this(name, id, "Undeclared");
    }

    // Main constructor
    Student(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;

        studentCount++;
    }

    // Method
    void introduce() {
        System.out.println(
            "I am " + this.name +
            ", ID: " + this.id +
            ", Department: " + this.department
        );
    }

    // Method overloading
    void study() {
        System.out.println(this.name + " is studying.");
    }

    void study(int hours) {
        System.out.println(
            this.name + " studied for " + hours + " hours."
        );
    }

    // Static method
    static int getStudentCount() {
        return studentCount;
    }
}
public class test {

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Rahim");

        Student s3 = new Student(
            "Karim",
            102
        );

        Student s4 = new Student(
            "Hasan",
            103,
            "Software Engineering"
        );

        s1.introduce();
        s2.introduce();
        s3.introduce();
        s4.introduce();

        s4.study();

        s4.study(5);

        System.out.println(
            Student.UNIVERSITY
        );

        System.out.println(
            Student.getStudentCount()
        );
    }
}