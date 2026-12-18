class Student {
    int studentId;
    String name;
    static int totalStudents = 0;

    Student(int id, String n) {
        studentId = id;
        name = n;
        totalStudents++;
    }

    void display() {
        System.out.println(studentId + " " + name);
    }

    static void displayTotal() {
        System.out.println("Total Students: " + totalStudents);
    }
}

public class Static1 {
    public static void main(String[] args) {
        Student s1 = new Student(117, "Arjun");
        Student s2 = new Student(128, "Boomiga");
        Student s3 = new Student(136, "Harini");
        Student s4 = new Student(145, "Sudharsan");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayTotal();
    }
}