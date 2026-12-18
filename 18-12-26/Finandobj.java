class Student {
    int rollNo;
    String name;

    Student(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo + " " + name);
    }
}

class Finandobj {
    public static void main(String[] args) {

        final Student s1 = new Student(101, "Gokul");

        s1.display();

        s1.name = "Dhinesh";
        s1.rollNo = 102;

        s1.display();

    }
}