
class Institution {
    String name;
    String location;

    Institution() {
        System.out.println("Institution Constructor");
        name = "Hindusthan University";
        location = "Coimbatore";
    }

    void display() {
        System.out.println("Institution: " + name);
        System.out.println("Location: " + location);
    }
}

class College extends Institution {
    String university;
    int departments;

    College() {
        System.out.println("College Constructor");
        university = "Anna University";
        departments = 10;
    }

    void display() {
        super.display();
        System.out.println("University: " + university);
        System.out.println("Departments: " + departments);
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department() {
        System.out.println("Department Constructor");
        deptName = "Information Technology";
        hod = "Dr. Kumar";
    }

    void display() {
        super.display();
        System.out.println("Department: " + deptName);
        System.out.println("HOD: " + hod);
    }

    protected void finalize() {
        System.out.println("Department Destroyed");
    }
}

public class Univercityhierarchy {
    public static void main(String[] args) {

        Department d = new Department();

        System.out.println("\nUniversity Details:");
        d.display();

        d = null;

        System.gc();
    }
}