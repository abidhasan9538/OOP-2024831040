class Product {
    String name;
    String category;
    String brand;
    double price;

    Product(String name, String category, String brand, double price){
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
    }

    void display(){
        System.out.println("  " + name + " | " + category + " | " + brand + " | $" + price);
    }
}

public class productFilter {
    static Product[] products = {
        new Product("iPhone 15", "electronics", "Apple", 799),
        new Product("MacBook Air", "electronics", "Apple", 1099),
        new Product("Galaxy Buds", "electronics", "Samsung", 149),
        new Product("Air Max", "fashion", "Nike", 180),
        new Product("Hoodie", "fashion", "Nike", 60),
        new Product("T-Shirt", "fashion", "Zara", 25)
    };

    // By category
    static void filterProducts(String category){
        System.out.println("Searching for category: " + category);
        for(Product p : products){
            if(p.category.equalsIgnoreCase(category)) p.display();
        }
    }

    // By price range
    static void filterProducts(double minPrice, double maxPrice){
        System.out.println("Searching for price between $" + minPrice + " and $" + maxPrice);
        for(Product p : products){
            if(p.price >= minPrice && p.price <= maxPrice) p.display();
        }
    }

    // By brand (extra boolean parameter to make the signature different from category)
    static void filterProducts(String brand, boolean byBrand){
        System.out.println("Searching for brand: " + brand);
        for(Product p : products){
            if(p.brand.equalsIgnoreCase(brand)) p.display();
        }
    }

    // By category and price range
    static void filterProducts(String category, double minPrice, double maxPrice){
        System.out.println("Searching for category: " + category + ", price between $" + minPrice + " and $" + maxPrice);
        for(Product p : products){
            if(p.category.equalsIgnoreCase(category) && p.price >= minPrice && p.price <= maxPrice) p.display();
        }
    }

    // By category, price range and brand
    static void filterProducts(String category, double minPrice, double maxPrice, String brand){
        System.out.println("Searching for category: " + category + ", price between $" + minPrice + " and $" + maxPrice + ", brand: " + brand);
        for(Product p : products){
            if(p.category.equalsIgnoreCase(category) && p.price >= minPrice && p.price <= maxPrice
                    && p.brand.equalsIgnoreCase(brand)) p.display();
        }
    }

    public static void main(String[] args){
        filterProducts("electronics");
        System.out.println();
        filterProducts(100, 500);
        System.out.println();
        filterProducts("Nike", true);
        System.out.println();
        filterProducts("electronics", 100, 1000);
        System.out.println();
        filterProducts("fashion", 50, 200, "Nike");
    }
}
