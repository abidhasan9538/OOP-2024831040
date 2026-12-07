class Student {

    private String name;
    private int id;
    private String department;

    private static int studentCount = 0;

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
            "Student: " + this.name +
            ", ID: " + this.id +
            ", Department: " + this.department
        );
    }

    // Method overloading
    void study() {

        System.out.println(
            this.name + " is studying."
        );
    }

    void study(int hours) {

        System.out.println(
            this.name +
            " studied for " +
            hours +
            " hours."
        );
    }

    // Method
    void enroll(Course course) {

        System.out.println(
            this.name +
            " enrolled in " +
            course.getCourseName()
        );
    }

    // Static method
    static int getStudentCount() {
        return studentCount;
    }
}


class Course {

    private String courseName;
    private String courseCode;

    // Constructor
    Course(String courseName, String courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
    }

    String getCourseName() {
        return this.courseName;
    }

    void displayCourse() {

        System.out.println(
            "Course: " + this.courseName +
            " (" + this.courseCode + ")"
        );
    }
}


class Teacher {

    private String name;
    private String department;

    Teacher(String name, String department) {
        this.name = name;
        this.department = department;
    }

    void teach(Course course) {

        System.out.println(
            this.name +
            " is teaching " +
            course.getCourseName()
        );
    }
}


public class University {

    public static void main(String[] args) {

        // Creating students using overloaded constructors
        Student s1 =
            new Student(
                "Rahim",
                101,
                "Software Engineering"
            );

        Student s2 =
            new Student(
                "Karim",
                102
            );

        // Creating courses
        Course c1 =
            new Course(
                "Object Oriented Programming",
                "SWE-221"
            );

        Course c2 =
            new Course(
                "Data Structures",
                "SWE-223"
            );

        // Creating teacher
        Teacher t1 =
            new Teacher(
                "Dr. Hasan",
                "Software Engineering"
            );

        // Student methods
        s1.introduce();

        s1.study();

        // Overloaded method
        s1.study(4);

        // Student enrolls
        s1.enroll(c1);
        s2.enroll(c2);

        // Course method
        c1.displayCourse();

        // Teacher teaches course
        t1.teach(c1);

        // Static method
        System.out.println(
            "\nUniversity: " + Student.UNIVERSITY
        );

        System.out.println(
            "Total students: " +
            Student.getStudentCount()
        );
    }
}