import java.util.Arrays;

class Booking {

    private String guestName;
    private int roomNumber;
    private String[] services;

    // Constructor
    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }

    Booking(Booking b) {
        this.guestName = b.guestName;
        this.roomNumber = b.roomNumber;
        this.services = b.services.clone();
    }

    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return services.clone();
    }

    void display() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " + Arrays.toString(services));
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        String[] arr = {"Spa", "Breakfast", "WiFi"};

        Booking b1 = new Booking("Arun", 101, arr);

        System.out.println("Original Booking:");
        b1.display();

        arr[0] = "Gym";

        System.out.println("After changing original array:");
        b1.display();

        String[] temp = b1.getServices();
        temp[1] = "Swimming Pool";

        System.out.println("After changing getter array:");
        b1.display();

        Booking b2 = new Booking(b1);

        System.out.println("Copied Booking:");
        b2.display();
    }
}
