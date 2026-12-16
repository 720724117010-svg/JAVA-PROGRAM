class Vehicle {
    String regNo, brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle default constructor");
    }

    Vehicle(String regNo, String brand, double rent) {
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
        System.out.println("Vehicle parameterized constructor");
    }

    Vehicle(Vehicle v) {
        this(v.regNo, v.brand, v.rent);
        System.out.println("Vehicle copy constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        System.out.println("Car default constructor");
    }

    Car(String r, String b, double rent, int seats, boolean ac) {
        super(r, b, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car parameterized constructor");
    }

    Car(Car c) {
        super(c);
        this.seats = c.seats;
        this.ac = c.ac;
        System.out.println("Car copy constructor");
    }

    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + total * 0.10;
        }

        return total;
    }

    void display() {
        System.out.println(regNo + " " + brand);
        System.out.println("Rent: " + calculateRent(5));
    }
}

public class Inheritance3 {
    public static void main(String[] args) {
        Car c1 = new Car("TN01", "Toyota", 2000, 5, true);
        Car c2 = new Car(c1);

        c1.display();
        c2.display();
    }
}