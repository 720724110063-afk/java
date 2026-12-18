class Examination {
    public double calculateResult() {
        return 0;
    }

    public static void examType() {
        System.out.println("General examination (static method)");
    }
}

class TheoryExamination extends Examination {
    private double written;
    private double internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    @Override
    public double calculateResult() {
        return written * 0.80 + internal * 0.20;
    }

    public static void examType() {
        System.out.println("Theory examination (static method hidden)");
    }
}

class PracticalExamination extends Examination {
    private double practical;
    private double viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

    @Override
    public double calculateResult() {
        return practical * 0.60 + viva * 0.40;
    }
}

class ProjectExamination extends Examination {
    private double project;
    private double presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    @Override
    public double calculateResult() {
        return project * 0.70 + presentation * 0.30;
    }
}

public class Q3_ExaminationResults {
    public static void main(String[] args) {
        Examination[] exams = {
            new TheoryExamination(80, 90),
            new PracticalExamination(90, 80),
            new ProjectExamination(85, 95)
        };

        for (Examination e : exams) {
            System.out.println(e.getClass().getSimpleName()
                    + " result: " + e.calculateResult());
        }

        Examination e = new TheoryExamination(80, 90);
        System.out.println("\nBase reference + Theory object: " + e.calculateResult());

        System.out.println("\nStatic method hiding:");
        Examination.examType();
        TheoryExamination.examType();

        System.out.println("\nCompile-time overload selection example:");
        printValue(10);
        printValue("Java");
    }

    static void printValue(int value) {
        System.out.println("Integer overload: " + value);
    }

    static void printValue(String value) {
        System.out.println("String overload: " + value);
    }
}

/*
Notes:
- The actual object type selects an overridden instance method at runtime.
- Static methods are hidden, not overridden; selection uses reference/class type.
- A final method cannot be overridden.
- Constructors cannot be overridden because they are not inherited.
*/
