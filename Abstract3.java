abstract class Question {

    private final String questionText;
    private final int maxMarks;

    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    abstract int evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }

    int getMaxMarks() {
        return maxMarks;
    }
}

class MCQ extends Question {

    private final String correctAnswer;

    MCQ(String questionText, int maxMarks, String correctAnswer) {
        super(questionText, maxMarks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    int evaluateAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer) ? getMaxMarks() : 0;
    }
}

class Descriptive extends Question {

    private final String modelAnswer;

    Descriptive(String questionText, int maxMarks, String modelAnswer) {
        super(questionText, maxMarks);
        this.modelAnswer = modelAnswer;
    }

    @Override
    int evaluateAnswer(String answer) {
        return modelAnswer.equalsIgnoreCase(answer) ? getMaxMarks() : 0;
    }
}

public class Abstract3 {

    public static void main(String[] args) {

        MCQ q1 = new MCQ("Which language is platform independent?", 5, "Java");

        Descriptive q2 = new Descriptive(
            "What is Java?", 10,
            "Java is an object oriented programming language"
        );

        System.out.println("MCQ Question:");
        q1.displayQuestion();
        System.out.println("Marks Obtained: " + q1.evaluateAnswer("Java"));

        System.out.println("\nDescriptive Question:");
        q2.displayQuestion();
        System.out.println("Marks Obtained: " +
            q2.evaluateAnswer("Java is an object oriented programming language"));
    }
}
