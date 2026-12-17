class Employeepayrollmanage {

    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    Employeepayrollmanage(String n, double s) {

        employeeId = nextId++;
        name = n;
        salary = s;

        totalEmployees++;
    }

    void display() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    static void displayTotalEmployees() {

        System.out.println("Total Employees: " + totalEmployees);
    }

    public static void main(String[] args) {

        Employeepayrollmanage e1 =
            new Employeepayrollmanage("Gokul", 25000);

        Employeepayrollmanage e2 =
            new Employeepayrollmanage("Arun", 30000);

        Employeepayrollmanage e3 =
            new Employeepayrollmanage("Kumar", 35000);

        Employeepayrollmanage e4 =
            new Employeepayrollmanage("Rahul", 40000);

        Employeepayrollmanage e5 =
            new Employeepayrollmanage("Vijay", 45000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employeepayrollmanage.displayTotalEmployees();
    }
}
