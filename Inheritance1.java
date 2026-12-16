class Employee {
    int id;
    String name;
    double basicSalary;

    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0;
    }

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        bonusPercentage = 0;
        teamSize = 0;
    }

    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {
        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    void display() {
        super.display();

        double bonus = basicSalary * bonusPercentage / 100;
        double totalSalary = basicSalary + bonus;

        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Bonus Amount: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }
}

public class Inheritance1{
    public static void main(String[] args) {

        Manager m1 = new Manager(
            101, "Arun", 50000, 10, 5
        );

        Manager m2 = new Manager();

        System.out.println("Manager 1 Details");
        m1.display();

        System.out.println("\nManager 2 Details");
        m2.display();
    }
}
