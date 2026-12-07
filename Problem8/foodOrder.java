// Practice Problem 08(b)
class Restaurant {
    String name;

    Restaurant(String name){
        this.name = name;
    }

    double getTaxRate(){
        return 0.10;   // standard 10% tax
    }

    double calculateTotalBill(double foodPrice){
        return foodPrice + foodPrice * getTaxRate();
    }

    int estimateDeliveryTime(){
        return 40;     // minutes
    }

    void showOrder(double foodPrice){
        System.out.println(name + " (" + getClass().getSimpleName() + ")");
        System.out.println("  Food price: " + foodPrice + ", Tax: " + (int)(getTaxRate() * 100) + "%");
        System.out.println("  Total bill: " + calculateTotalBill(foodPrice));
        System.out.println("  Delivery time: " + estimateDeliveryTime() + " mins");
    }
}

class FastFoodRestaurant extends Restaurant {
    FastFoodRestaurant(String name){
        super(name);
    }

    @Override
    double getTaxRate(){
        return 0.15;   // special fast food tax
    }

    @Override
    int estimateDeliveryTime(){
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {
    FineDiningRestaurant(String name){
        super(name);
    }

    @Override
    int estimateDeliveryTime(){
        return 60;     // longer food preparation
    }
}

public class foodOrder {
    public static void main(String[] args){
        Restaurant[] restaurants = {
            new Restaurant("Hotel Panshi"),
            new FastFoodRestaurant("Burger Express"),
            new FineDiningRestaurant("The Royal Table")
        };

        double foodPrice = 1000;
        for(Restaurant r : restaurants){
            r.showOrder(foodPrice);
        }
    }
}
