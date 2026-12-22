abstract class Device {

    private final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device switched OFF");
    }

    void displayDetails() {
        System.out.println("Device ID: " + deviceId);
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light switched ON");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan switched ON");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner switched ON");
    }
}

public class Abstract7 {

    public static void main(String[] args) {

        Light l1 = new Light(101);
        Fan f1 = new Fan(102);
        AirConditioner a1 = new AirConditioner(103);

        System.out.println("Light:");
        l1.displayDetails();
        l1.switchOn();
        l1.switchOff();

        System.out.println("\nFan:");
        f1.displayDetails();
        f1.switchOn();
        f1.switchOff();

        System.out.println("\nAir Conditioner:");
        a1.displayDetails();
        a1.switchOn();
        a1.switchOff();
    }
}
