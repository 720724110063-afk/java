abstract class Employee {

    final int empId;
    String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    double basicSalary;

    TeachingStaff(int id, String name, double salary) {
        super(id, name);
        this.basicSalary = salary;
    }

    double calculateSalary() {
        return basicSalary + 5000;
    }
}

class AdministrativeStaff extends Employee {

    double basicSalary;

    AdministrativeStaff(int id, String name, double salary) {
        super(id, name);
        this.basicSalary = salary;
    }

    double calculateSalary() {
        return basicSalary + 3000;
    }
}

class Q1_UniversityEmployee {
    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff(101, "Gokul", 25000);

        AdministrativeStaff a =
            new AdministrativeStaff(102, "Arun", 20000);

        t.display();

        System.out.println();

        a.display();
    }
}