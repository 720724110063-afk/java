
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int rollNo, String department) {
        super(name, age);
        this.rollNo = rollNo;
        this.department = department;
    }

    void display() {
        super.display();
        System.out.println("Roll No: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNo,
                    String department, double cgpa, String thesisTitle) {
        super(name, age, rollNo, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesisTitle);
        System.out.println("Result: " + result());
        System.out.println("------------------");
    }
}

public class Studentresultsystem {
    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent(
            "Gokul", 21, 101, "IT", 9.0, "Artificial Intelligence");

        GraduateStudent s2 = new GraduateStudent(
            "Arun", 22, 102, "CSE", 7.5, "Machine Learning");

        GraduateStudent s3 = new GraduateStudent(
            "Ravi", 23, 103, "ECE", 6.5, "IoT Technology");

        s1.display();
        s2.display();
        s3.display();
    }
}