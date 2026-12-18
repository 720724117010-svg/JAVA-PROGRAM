
class Vehicle {

    protected void startEngine() {
        System.out.println("Starting vehicle engine");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing is in progress");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine started using ignition");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 8.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
        System.out.println("Mileage: " + calculateMileage() + " km/kWh");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine and electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
        System.out.println("Combined mileage: " + calculateMileage()
                + " km/litre equivalent");
    }
}

public class Overriding5 {

    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();

        System.out.println("PETROL CAR");
        v.startEngine();
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        v = new ElectricCar();

        System.out.println("ELECTRIC CAR");
        v.startEngine();
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        v = new HybridCar();

        System.out.println("HYBRID CAR");
        v.startEngine();
        v.displayVehicleDetails();
        v.serviceVehicle();
    }
}
