abstract class Patient {

    private final int patientId;
    private String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateCharge();

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: Rs." + calculateCharge());
    }
}

class Inpatient extends Patient {

    private double roomCharge;
    private double treatmentCharge;

    Inpatient(int id, String name, double roomCharge, double treatmentCharge) {
        super(id, name);
        this.roomCharge = roomCharge;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    double calculateCharge() {
        return roomCharge + treatmentCharge;
    }
}

class Outpatient extends Patient {

    private double consultationFee;
    private double medicineCharge;

    Outpatient(int id, String name, double consultationFee, double medicineCharge) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    double calculateCharge() {
        return consultationFee + medicineCharge;
    }
}

public class Abstract5 {

    public static void main(String[] args) {

        Inpatient p1 = new Inpatient(143, "Boomiga", 5000, 3000);

        Outpatient p2 = new Outpatient(165, "Sudharsan", 500, 1000);

        System.out.println("Inpatient Details:");
        p1.displayDetails();

        System.out.println("\nOutpatient Details:");
        p2.displayDetails();
    }
}
