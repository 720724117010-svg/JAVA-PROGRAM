abstract class Vehicle {

    private final String registrationNumber;
    protected double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);

    void displayDetails(int days) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: Rs." + rentalRate);
        System.out.println("Total Rental: Rs." + calculateRental(days));
    }
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRental(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days;
    }
}

public class Abstract4 {

    public static void main(String[] args) {

        Car c1 = new Car("TN38AB1234", 2000);
        Bike b1 = new Bike("TN38CD5678", 500);

        System.out.println("Car Details:");
        c1.displayDetails(3);

        System.out.println("\nBike Details:");
        b1.displayDetails(3);
    }
}
