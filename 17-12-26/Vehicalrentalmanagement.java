class Vehicalrentalmanagement {

    int registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicalrentalmanagement(int number, String type) {

        registrationNumber = number;
        vehicleType = type;

        totalVehicles++;
    }

    void display() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("----------------------");
    }

    static void displayTotalVehicles() {

        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    static void compareCategory(Vehicalrentalmanagement v1,
                                Vehicalrentalmanagement v2) {

        if (v1.vehicleType.equalsIgnoreCase(v2.vehicleType)) {
            System.out.println("Both vehicles belong to the same category.");
        } else {
            System.out.println("Both vehicles belong to different categories.");
        }
    }

    public static void main(String[] args) {

        Vehicalrentalmanagement v1 =
            new Vehicalrentalmanagement(101, "Car");

        Vehicalrentalmanagement v2 =
            new Vehicalrentalmanagement(102, "Bike");

        Vehicalrentalmanagement v3 =
            new Vehicalrentalmanagement(103, "Car");

        Vehicalrentalmanagement v4 =
            new Vehicalrentalmanagement(104, "Bus");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        displayTotalVehicles();

        System.out.println("\nVehicle Category Comparison");

        Vehicalrentalmanagement.compareCategory(v1, v3);

        Vehicalrentalmanagement.compareCategory(v1, v2);
    }
}
