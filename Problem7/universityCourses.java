import java.util.ArrayList;

class Student {
    int id;
    String name;
    String program;

    Student(int id, String name, String program){
        this.id = id;
        this.name = name;
        this.program = program;
    }
}

class Instructor {
    int id;
    String name;
    String department;
    String title;

    Instructor(int id, String name, String department, String title){
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }
}

class Course {
    int id;
    String syllabus;
    String title;
    String credits;
    String prerequisite;

    Course(int id, String syllabus, String title, String credits, String prerequisite){
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }
}

// Connects one Student, one Instructor and one Course
// (a student/instructor/course can be in many offerings -> one-to-many)
class CourseOffering {
    Student student;
    Instructor instructor;
    Course course;
    String time;
    int sectionNo;
    int roomId;
    int year;
    String semester;

    CourseOffering(Student student, Instructor instructor, Course course,
                   String time, int sectionNo, int roomId, int year, String semester){
        this.student = student;
        this.instructor = instructor;
        this.course = course;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;
    }

    void display(){
        System.out.println(student.name + " (" + student.program + ") takes " + course.title
                + " [" + course.credits + " cr] with " + instructor.title + " " + instructor.name
                + " | Sec " + sectionNo + ", Room " + roomId + ", " + time + ", " + semester + " " + year);
    }
}

public class universityCourses {
    public static void main(String[] args){
        Student s1 = new Student(1, "Abid", "CSE");
        Student s2 = new Student(2, "Nadia", "EEE");

        Instructor i1 = new Instructor(10, "Dr. Hasan", "CSE", "Professor");
        Instructor i2 = new Instructor(11, "Ms. Akter", "Math", "Lecturer");

        Course c1 = new Course(100, "Classes, Objects, Inheritance", "Object Oriented Programming", "3", "Structured Programming");
        Course c2 = new Course(101, "Matrices, Vectors", "Linear Algebra", "3", "None");

        ArrayList<CourseOffering> offerings = new ArrayList<>();
        offerings.add(new CourseOffering(s1, i1, c1, "10:00 AM", 1, 301, 2026, "S1"));
        offerings.add(new CourseOffering(s1, i2, c2, "12:00 PM", 2, 205, 2026, "S1"));
        offerings.add(new CourseOffering(s2, i1, c1, "10:00 AM", 1, 301, 2026, "S1"));

        System.out.println("All course offerings:");
        for(CourseOffering o : offerings) o.display();

        System.out.println("\nCourses taken by " + s1.name + ":");
        for(CourseOffering o : offerings){
            if(o.student == s1) System.out.println("  " + o.course.title);
        }

        System.out.println("\nStudents taught by " + i1.name + ":");
        for(CourseOffering o : offerings){
            if(o.instructor == i1) System.out.println("  " + o.student.name);
        }
    }
}
