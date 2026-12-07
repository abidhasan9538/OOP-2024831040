import java.util.Scanner;

class Car {
    String name;
    String model;

    static int carCount = 0;
    Car(String n,String m){
        
        System.out.println("You have created a car named "+n +" of model "+m);
        carCount++;
    }
    static int getCarCount()
    {
        return carCount;
    }
}


public class Showroom {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    while(true){
    String carname, modelname;
    carname = scanner.nextLine();
    modelname = scanner.nextLine();
    
    Car car1 = new Car(carname, modelname);
    
    int cars = Car.getCarCount();
    System.out.println("Number of cars in the showroom: "+ cars);
    }
    }

}
