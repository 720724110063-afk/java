
abstract class Employee {

    final String policyCode;
    String name;
    int totalDays;
    int absentDays;
    double dailySalary;

    Employee(String policyCode, String name, double dailySalary) {
        this.policyCode = policyCode;
        this.name = name;
        this.dailySalary = dailySalary;
    }

    void recordAttendance(int totalDays, int absentDays) {
        this.totalDays = totalDays;
        this.absentDays = absentDays;
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Employee Name: " + name);
        System.out.println("Total Days: " + totalDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String code, String name, double salary) {
        super(code, name, salary);
    }

    @Override
    double calculateDeduction() {
        return dailySalary * absentDays;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String code, String name, double salary) {
        super(code, name, salary);
    }

    @Override
    double calculateDeduction() {
        return dailySalary * absentDays * 1.5;
    }
}

class Q8_EmpAttendanceSys {
    public static void main(String[] args) {

        PermanentEmployee p =
            new PermanentEmployee("POL101", "Gokul", 1000);

        p.recordAttendance(30, 2);

        System.out.println("Permanent Employee Report");
        p.generateReport();

        System.out.println();

        ContractEmployee c =
            new ContractEmployee("POL102", "Dhinesh", 800);

        c.recordAttendance(30, 3);

        System.out.println("Contract Employee Report");
        c.generateReport();
    }
}
