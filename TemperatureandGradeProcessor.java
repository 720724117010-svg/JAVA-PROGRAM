class Student {

    public static void main(String[] args) {

        int m1, m2, m3;
        double w1 = 0.4, w2 = 0.3, w3 = 0.3;
        double avg;
        String grade;
        boolean pass;

        m1 = 95;
        m2 = 90;
        m3 = 85;

        avg = (m1 * w1) + (m2 * w2) + (m3 * w3);

        grade = (avg >= 90) ? "A" :
                (avg >= 75) ? "B" :
                (avg >= 60) ? "C" : "F";

        pass = (avg >= 40) &&
               ((m1 >= 35 && m2 >= 35) ||
                (m1 >= 35 && m3 >= 35) ||
                (m2 >= 35 && m3 >= 35));

        System.out.println("Student 1");
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);
        System.out.println("Pass: " + pass);


        m1 = 80;
        m2 = 75;
        m3 = 70;

        avg = (m1 * w1) + (m2 * w2) + (m3 * w3);

        grade = (avg >= 90) ? "A" :
                (avg >= 75) ? "B" :
                (avg >= 60) ? "C" : "F";

        pass = (avg >= 40) &&
               ((m1 >= 35 && m2 >= 35) ||
                (m1 >= 35 && m3 >= 35) ||
                (m2 >= 35 && m3 >= 35));

        System.out.println("\nStudent 2");
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);
        System.out.println("Pass: " + pass);


        m1 = 30;
        m2 = 90;
        m3 = 80;

        avg = (m1 * w1) + (m2 * w2) + (m3 * w3);

        grade = (avg >= 90) ? "A" :
                (avg >= 75) ? "B" :
                (avg >= 60) ? "C" : "F";

        pass = (avg >= 40) &&
               ((m1 >= 35 && m2 >= 35) ||
                (m1 >= 35 && m3 >= 35) ||
                (m2 >= 35 && m3 >= 35));

        System.out.println("\nStudent 3");
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);
        System.out.println("Pass: " + pass);


        m1 = 20;
        m2 = 25;
        m3 = 30;

        avg = (m1 * w1) + (m2 * w2) + (m3 * w3);

        grade = (avg >= 90) ? "A" :
                (avg >= 75) ? "B" :
                (avg >= 60) ? "C" : "F";

        pass = (avg >= 40) &&
               ((m1 >= 35 && m2 >= 35) ||
                (m1 >= 35 && m3 >= 35) ||
                (m2 >= 35 && m3 >= 35));

        System.out.println("\nStudent 4");
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);
        System.out.println("Pass: " + pass);
    }
}