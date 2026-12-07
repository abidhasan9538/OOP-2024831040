class Car {
    String owner;
    String brandName;
    String serialNumber;
    double fuel;          // in litres
    boolean running = false;

    Car(String owner, String brandName, String serialNumber, double fuel){
        this.owner = owner;
        this.brandName = brandName;
        this.serialNumber = serialNumber;
        this.fuel = fuel;
    }

    void start(){
        if(running){
            System.out.println(brandName + " is already running.");
        } else if(fuel <= 0){
            System.out.println(brandName + " cannot start. No fuel!");
        } else {
            running = true;
            System.out.println(brandName + " started.");
        }
    }

    void stop(){
        if(!running){
            System.out.println(brandName + " is already stopped.");
        } else {
            running = false;
            System.out.println(brandName + " stopped.");
        }
    }

    void checkFuel(){
        System.out.println(brandName + " has " + fuel + " litres of fuel.");
    }

    void refuel(double litres){
        fuel += litres;
        System.out.println("Added " + litres + " litres to " + brandName);
    }

    void showInfo(){
        System.out.println("Owner: " + owner + ", Brand: " + brandName + ", Serial: " + serialNumber);
    }
}

public class carDemo {
    public static void main(String[] args){
        Car c1 = new Car("Abid", "Toyota", "TY-1001", 20);
        Car c2 = new Car("Rahim", "Honda", "HN-2002", 0);

        c1.showInfo();
        c1.checkFuel();
        c1.start();
        c1.start();
        c1.stop();

        System.out.println();
        c2.showInfo();
        c2.checkFuel();
        c2.start();
        c2.refuel(15);
        c2.start();
        c2.stop();
    }
}
