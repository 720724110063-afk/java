abstract class Employee {
    protected String name;
    protected int emp_id;

    public Employee(String name, int emp_id) {
        this.name = name;
        this.emp_id = emp_id;
    }

    abstract double calculateSalary();

    public void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + emp_id);
        System.out.println("Monthly Salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    double mon_sal;

    public FullTimeEmployee(String name, int emp_id, double mon_sal) {
        super(name, emp_id);
        this.mon_sal = mon_sal;
    }

    double calculateSalary() {
        return mon_sal;
    }
}

public class main {
    public static void main(String args[]) {
        FullTimeEmployee e1 =
            new FullTimeEmployee("John", 101, 50000);

        e1.display();
    }
}
