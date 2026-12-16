class Institution {
    Institution() {
        System.out.println("Institution created");
    }

    void cleanup() {
        System.out.println("Institution cleaned");
    }
}

class College extends Institution {
    College() {
        System.out.println("College created");
    }

    void cleanup() {
        System.out.println("College cleaned");
        super.cleanup();
    }
}

class Department extends College {
    Department() {
        System.out.println("Department created");
    }

    void cleanup() {
        System.out.println("Department cleaned");
        super.cleanup();
    }
}

public class Inheritance6 {
    public static void main(String[] args) {
        Department d = new Department();

        System.out.println("Cleaning up:");

        d.cleanup();
    }
}