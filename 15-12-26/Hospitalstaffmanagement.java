 
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }
}

class Doctor extends Staff {
    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + fee * patients;
    }
}

class Nurse extends Staff {
    String shift;
    int ward;

    Nurse(int id, String name, double salary,
          String shift, int ward) {
        super(id, name, salary);
        this.shift = shift;
        this.ward = ward;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + 2000;
        return salary;
    }
}

class Technician extends Staff {
    String lab;
    int certifications;

    Technician(int id, String name, double salary,
               String lab, int certifications) {
        super(id, name, salary);
        this.lab = lab;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + certifications * 1000;
    }
}

public class Hospitalstaffmanagement {
    public static void main(String[] args) {

        Staff staff[] = {
            new Doctor(101, "Arun", 30000, "Cardiology", 500, 10),
            new Nurse(102, "Priya", 20000, "Night", 5),
            new Technician(103, "Ravi", 25000, "Blood Lab", 3)
        };

        for (Staff s : staff) {
            System.out.println("ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Salary: " + s.calculatePay());
            System.out.println("-------------------");
        }
    }
}