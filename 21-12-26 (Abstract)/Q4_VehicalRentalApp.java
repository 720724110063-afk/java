abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRent();

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
        System.out.println("Total Rent: " + calculateRent());
    }
}

class Car extends Vehicle {

    int days;

    Car(String registrationNumber, double rentalRate, int days) {
        super(registrationNumber, rentalRate);
        this.days = days;
    }

    double calculateRent() {
        return rentalRate * days;
    }
}

class Bike extends Vehicle {

    int hours;

    Bike(String registrationNumber, double rentalRate, int hours) {
        super(registrationNumber, rentalRate);
        this.hours = hours;
    }

    double calculateRent() {
        return rentalRate * hours;
    }
}

class Q4_VehicalRentalApp {
    public static void main(String[] args) {

        Car c = new Car("TN57AB1234", 1500, 3);

        Bike b = new Bike("TN57CD5678", 100, 5);

        System.out.println("CAR DETAILS");
        c.display();

        System.out.println();

        System.out.println("BIKE DETAILS");
        b.display();
    }
}
