class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    Student(int rollNo, String name) {
        this(rollNo, name, "General", 50000.0);
    }

    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees,
             name.toLowerCase().replace(" ", "") + "@gmail.com");
    }

    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {


        Student s1 = new Student(101, "Arun");

        Student s2 = new Student(102, "Bala", "Java");

        Student s3 = new Student(103, "Charan", "Python", 60000);

        Student s4 = new Student(104, "David", "Java",
                                 75000, "david@gmail.com");

        Student s5 = new Student(s3);

        System.out.println("STUDENT DETAILS");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();


        s3.name = "Kumar";
        s3.fees = 90000;

        System.out.println("\nAFTER CHANGING ORIGINAL STUDENT");

        System.out.println("Original Student:");
        s3.display();

        System.out.println("Copied Student:");
        s5.display();
    }
}
