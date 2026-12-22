abstract class Employee {

    private final int policyCode;
    private String name;
    protected int absentDays;
    protected double dailySalary;

    Employee(int policyCode, String name, double dailySalary) {
        this.policyCode = policyCode;
        this.name = name;
        this.dailySalary = dailySalary;
    }

    void recordAttendance(int absentDays) {
        this.absentDays = absentDays;
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Employee Name: " + name);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: Rs." + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, double dailySalary) {
        super(id, name, dailySalary);
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(int id, String name, double dailySalary) {
        super(id, name, dailySalary);
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary * 1.5;
    }
}

public class Abstract8 {

    public static void main(String[] args) {

        PermanentEmployee p1 =
            new PermanentEmployee(101, "Arun", 1000);

        ContractEmployee c1 =
            new ContractEmployee(102, "Priya", 800);

        System.out.println("Permanent Employee Report:");
        p1.recordAttendance(2);
        p1.generateReport();

        System.out.println("\nContract Employee Report:");
        c1.recordAttendance(2);
        c1.generateReport();
    }
}
