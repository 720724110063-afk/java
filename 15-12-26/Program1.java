class Person {
    String name = "Gokul";
}

class Student extends Person {
    int rollNo = 101;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

public class Program1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}