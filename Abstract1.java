abstract class Employee {

    private final int employeeId;
    private final String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    private final double basicSalary;
    private final double allowance;

    TeachingStaff(int id, String name, double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {

    private final double basicSalary;
    private final double bonus;

    AdministrativeStaff(int id, String name, double basicSalary, double bonus) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class Abstract1 {

    public static void main(String[] args) {

        TeachingStaff t1 =
            new TeachingStaff(119, "Boomiga", 40000, 10000);

        AdministrativeStaff a1 =
            new AdministrativeStaff(138, "Sudharsan", 30000, 5000);

        System.out.println("Teaching Staff Details:");
        t1.displayDetails();

        System.out.println("\nAdministrative Staff Details:");
        a1.displayDetails();
    }
}

