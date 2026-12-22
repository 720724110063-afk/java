abstract class Question {

    String questionText;
    final int maxMarks;

    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    abstract void evaluate();

    void display() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}

class MCQ extends Question {

    String correctAnswer;
    String studentAnswer;

    MCQ(String questionText, int maxMarks,
        String correctAnswer, String studentAnswer) {

        super(questionText, maxMarks);
        this.correctAnswer = correctAnswer;
        this.studentAnswer = studentAnswer;
    }

    void evaluate() {
        if (correctAnswer.equals(studentAnswer)) {
            System.out.println("Marks Obtained: " + maxMarks);
        } else {
            System.out.println("Marks Obtained: 0");
        }
    }
}

class Descriptive extends Question {

    int obtainedMarks;

    Descriptive(String questionText, int maxMarks,
                int obtainedMarks) {

        super(questionText, maxMarks);
        this.obtainedMarks = obtainedMarks;
    }

    void evaluate() {
        System.out.println("Marks Obtained: " + obtainedMarks);
    }
}

class Q3_OnlineExamination {
    public static void main(String[] args) {

        MCQ m = new MCQ(
            "Java is a programming language?",
            5, "Yes", "Yes"
        );

        Descriptive d = new Descriptive(
            "Explain OOP concepts",
            10, 8
        );

        System.out.println("MCQ QUESTION");
        m.display();
        m.evaluate();

        System.out.println();

        System.out.println("DESCRIPTIVE QUESTION");
        d.display();
        d.evaluate();
    }
}
