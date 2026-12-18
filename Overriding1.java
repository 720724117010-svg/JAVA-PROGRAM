class Employee {
    int empId;
    String empName;

    Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    protected double calculateSalary() {
        return 0;
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    protected double calculateSalary() {
        return basicSalary + (basicSalary * 0.20)
                + (basicSalary * 0.10);
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    public double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    public double calculateSalary() {
        return 12000;
    }
}

public class Overriding1 {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(123, "Aadhi", 30000);
        System.out.println("PERMANENT EMPLOYEE");
        System.out.println("Employee ID: " + e.empId);
        System.out.println("Employee Name: " + e.empName);
        System.out.println("Salary: Rs." + e.calculateSalary());

        System.out.println();

        e = new ContractEmployee(136, "Boomiga", 20, 1000);
        System.out.println("CONTRACT EMPLOYEE");
        System.out.println("Employee ID: " + e.empId);
        System.out.println("Employee Name: " + e.empName);
        System.out.println("Salary: Rs." + e.calculateSalary());

        System.out.println();

        e = new Intern(147, "Seenu");
        System.out.println("INTERN");
        System.out.println("Employee ID: " + e.empId);
        System.out.println("Employee Name: " + e.empName);
        System.out.println("Salary: Rs." + e.calculateSalary());
    }
}

