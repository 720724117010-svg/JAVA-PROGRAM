class Consumer {
    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    Consumer(int num, double u) {
        consumerNumber = num;
        units = u;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
    }

    static void calculateBill(double units) {
        double bill = units * pricePerUnit;
        System.out.println("Bill Amount: Rs. " + bill);
    }

    static void updateRate(double rate) {
        pricePerUnit = rate;
    }
}

public class Static6 {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Initial Rate: " + Consumer.pricePerUnit);

        c1.display();
        Consumer.calculateBill(c1.units);

        c2.display();
        Consumer.calculateBill(c2.units);

        Consumer.updateRate(7.0);

        System.out.println("\nUpdated Rate: " + Consumer.pricePerUnit);

        Consumer.calculateBill(c1.units);
        Consumer.calculateBill(c2.units);
    }
}