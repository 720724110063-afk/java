abstract class Patient {

    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: "
                           + calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {

    double roomCharge;
    double treatmentFee;
    int days;

    Inpatient(int id, String name, double roomCharge,
              double treatmentFee, int days) {

        super(id, name);
        this.roomCharge = roomCharge;
        this.treatmentFee = treatmentFee;
        this.days = days;
    }

    double calculateTreatmentCharge() {
        return (roomCharge * days) + treatmentFee;
    }
}

class Outpatient extends Patient {

    double consultationFee;
    double medicineFee;

    Outpatient(int id, String name, double consultationFee,
               double medicineFee) {

        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
    }

    double calculateTreatmentCharge() {
        return consultationFee + medicineFee;
    }
}

class Q5_HospitalPatientManagement {
    public static void main(String[] args) {

        Inpatient i = new Inpatient(
            101, "Gokul", 2000, 3000, 3
        );

        Outpatient o = new Outpatient(
            102, "Arun", 500, 1000
        );

        System.out.println("INPATIENT DETAILS");
        i.display();

        System.out.println();

        System.out.println("OUTPATIENT DETAILS");
        o.display();
    }
}
