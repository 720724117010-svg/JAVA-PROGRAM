class Vehicle {
    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String reg, String type) {
        registrationNumber = reg;
        vehicleType = type;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    static void compareCategory(Vehicle v1, Vehicle v2) {
        if (v1.vehicleType.equals(v2.vehicleType)) {
            System.out.println("Same Vehicle Category");
        } else {
            System.out.println("Different Vehicle Categories");
        }
    }

    static void displayCount() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }
}

public class Static7 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.displayCount();

        Vehicle.compareCategory(v1, v2);
        Vehicle.compareCategory(v1, v3);
    }
}