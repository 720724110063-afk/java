class UniversityStudentReg01 {

    int studentId;
    String name;

    static int totalStudents = 0;

    UniversityStudentReg01(int id, String n) {
        studentId = id;
        name = n;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println("-------------------");
    }

    static void displayTotalStudents() {
        System.out.println("Total Registrations: " + totalStudents);
    }

    public static void main(String[] args) {

        UniversityStudentReg01 s1 =
            new UniversityStudentReg01(101, "Gokul");

        UniversityStudentReg01 s2 =
            new UniversityStudentReg01(102, "Arun");

        UniversityStudentReg01 s3 =
            new UniversityStudentReg01(103, "Kumar");

        UniversityStudentReg01 s4 =
            new UniversityStudentReg01(104, "Rahul");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        UniversityStudentReg01.displayTotalStudents();
    }
}
