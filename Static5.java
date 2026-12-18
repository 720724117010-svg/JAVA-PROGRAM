class Customer {
    String name;
    int cartProducts;

    static int totalProducts = 0;

    Customer(String n) {
        name = n;
        cartProducts = 0;
    }

    void addProducts(int count) {
        cartProducts += count;
        totalProducts += count;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Cart Products: " + cartProducts);
        System.out.println();
    }

    static void displayTotal() {
        System.out.println("Total Products: " + totalProducts);
    }
}

public class Static5 {
    public static void main(String[] args) {
        Customer c1 = new Customer("Arjun");
        Customer c2 = new Customer("Boomiga");
        Customer c3 = new Customer("Seenu");

        c1.addProducts(5);
        c2.addProducts(3);
        c3.addProducts(4);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotal();
    }
}