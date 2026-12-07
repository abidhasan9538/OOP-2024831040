class Student {

    static int x = 10;

    static {
        System.out.println("Static block");
    }

    int y = 20;

    {
        System.out.println("Instance block");
    }

    Student() {
        System.out.println("Constructor");
    }

    
}

public class Mn {
    public static void main(String[] args) {
        System.out.println("Main");
        Student s = new Student();
        Student s1 = new Student();
    }
}
