class Product {
    int productId;
    String name;
    double price;

    static double taxPercentage;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory System Initialized");
    }

    Product(int id, String n, double p) {
        productId = id;
        name = n;
        price = p;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        calculateFinalPrice(price);
        System.out.println();
    }

    static void calculateFinalPrice(double price) {
        double finalPrice = price + (price * taxPercentage / 100);
        System.out.println("Final Price: Rs. " + finalPrice);
    }

    static void updateTax(double tax) {
        taxPercentage = tax;
    }
}

public class Static10 {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Tablet", 15000);

        System.out.println("Initial Tax: " + Product.taxPercentage + "%");

        p1.display();
        p2.display();
        p3.display();

        Product.updateTax(12.0);

        System.out.println("Updated Tax: " + Product.taxPercentage + "%");

        Product.calculateFinalPrice(p1.price);
        Product.calculateFinalPrice(p2.price);
        Product.calculateFinalPrice(p3.price);
    }
}