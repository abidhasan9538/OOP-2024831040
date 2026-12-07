class Product {

    private String name;
    private double price;

    // Shared among all products
    private static int productCount = 0;

    // Constant
    public static final double TAX_RATE = 0.15;

    // Constructor
    Product(String name, double price) {
        this.name = name;
        this.price = price;

        productCount++;
    }

    String getName() {
        return this.name;
    }

    double getPrice() {
        return this.price;
    }

    // Calculate price with tax
    double getPriceWithTax() {

        return this.price +
               this.price * TAX_RATE;
    }

    // Static method
    static int getProductCount() {
        return productCount;
    }

    void display() {

        System.out.println(
            this.name +
            " - Tk. " +
            this.price
        );
    }
}


class Cart {

    private double total = 0;

    // Add one product
    void addProduct(Product product) {

        this.total += product.getPrice();

        System.out.println(
            product.getName() +
            " added to cart."
        );
    }

    // Method overloading
    void addProduct(Product product, int quantity) {

        this.total +=
            product.getPrice() * quantity;

        System.out.println(
            quantity +
            " x " +
            product.getName() +
            " added to cart."
        );
    }

    double getTotal() {
        return this.total;
    }

    double getTotalWithTax() {

        return this.total +
               this.total * Product.TAX_RATE;
    }

    void displayCart() {

        System.out.println(
            "\nCart total: Tk. " +
            this.total
        );

        System.out.println(
            "Total with tax: Tk. " +
            this.getTotalWithTax()
        );
    }
}


class Customer {

    private String name;
    private String email;

    private Cart cart;

    // Constructor
    Customer(String name, String email) {

        this.name = name;
        this.email = email;

        // Every customer gets a cart
        this.cart = new Cart();
    }

    // Add product to customer's cart
    void buy(Product product) {

        this.cart.addProduct(product);
    }

    // Overloaded buy method
    void buy(Product product, int quantity) {

        this.cart.addProduct(product, quantity);
    }

    void displayCart() {

        System.out.println(
            "\nCustomer: " + this.name
        );

        System.out.println(
            "Email: " + this.email
        );

        this.cart.displayCart();
    }
}


public class Ecommerce {

    public static void main(String[] args) {

        // Products
        Product keyboard =
            new Product(
                "Mechanical Keyboard",
                3000
            );

        Product mouse =
            new Product(
                "Gaming Mouse",
                1500
            );

        Product monitor =
            new Product(
                "Monitor",
                25000
            );

        // Customer
        Customer customer =
            new Customer(
                "Rahim",
                "rahim@gmail.com"
            );

        // Buy one keyboard
        customer.buy(keyboard);

        // Buy three mice
        customer.buy(mouse, 3);

        // Buy monitor
        customer.buy(monitor);

        // Display cart
        customer.displayCart();

        // Static information
        System.out.println(
            "\nTotal products created: " +
            Product.getProductCount()
        );

        System.out.println(
            "Tax rate: " +
            (Product.TAX_RATE * 100) +
            "%"
        );
    }
}