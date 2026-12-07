class Dog {
    String name;
    int age;
    String breed;

    Dog(String name, int age, String breed){
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    void bark(){
        System.out.println(name + " says: Woof! Woof!");
    }

    void spin(){
        System.out.println(name + " is spinning around.");
    }

    void run(){
        System.out.println(name + " is running fast.");
    }

    void showInfo(){
        System.out.println("Name: " + name + ", Age: " + age + ", Breed: " + breed);
    }
}

public class dogDemo {
    public static void main(String[] args){
        Dog d = new Dog("Tommy", 3, "German Shepherd");
        d.showInfo();
        d.bark();
        d.spin();
        d.run();
    }
}
