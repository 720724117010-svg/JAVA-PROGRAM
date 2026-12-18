
class Examination {

    void calculateResult() {
        System.out.println("General examination result");
    }

    static void examType() {
        System.out.println("General Examination");
    }

    void display() {
        System.out.println("Parent display method");
    }

    void showResult(int marks) {
        System.out.println("Marks: " + marks);
    }

    void showResult(String grade) {
        System.out.println("Grade: " + grade);
    }
}

class TheoryExamination extends Examination {

    double written, internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    @Override
    void calculateResult() {
        double result = written * 0.80 + internal * 0.20;
        System.out.println("Theory Result: " + result);
    }

    static void examType() {
        System.out.println("Theory Examination");
    }

    @Override
    void display() {
        System.out.println("Theory display method");
    }
}

class PracticalExamination extends Examination {

    double practical, viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

    @Override
    void calculateResult() {
        double result = practical * 0.60 + viva * 0.40;
        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {

    double project, presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    @Override
    void calculateResult() {
        double result = project * 0.70 + presentation * 0.30;
        System.out.println("Project Result: " + result);
    }
}

public class Overriding3 {

    public static void main(String[] args) {

        Examination[] exams = new Examination[3];

        exams[0] = new TheoryExamination(90, 80);
        exams[1] = new PracticalExamination(85, 90);
        exams[2] = new ProjectExamination(95, 85);

        System.out.println("EXAMINATION RESULTS");

        for (Examination exam : exams) {
            exam.calculateResult();
        }

        System.out.println("\nMETHOD HIDING");

        Examination e = new TheoryExamination(90, 80);

        Examination.examType();
        TheoryExamination.examType();

        System.out.println("\nMETHOD OVERRIDING");

        e.display();

        System.out.println("\nMETHOD OVERLOADING");

        e.showResult(90);
        e.showResult("A");
    }
}
