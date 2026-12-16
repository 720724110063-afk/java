class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    
    Vehicle() {
        System.out.println("Vehicle Default Constructor Called");
    }

    
    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;

        System.out.println("Vehicle Parameterized Constructor Called");
    }

    
    Vehicle(Vehicle v) {
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;

        System.out.println("Vehicle Copy Constructor Called");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    
    Car() {
        System.out.println("Car Default Constructor Called");
    }

    
    Car(String registrationNumber, String brand,
        double rentPerDay, int seats, boolean ac) {

        super(registrationNumber, brand, rentPerDay);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car Parameterized Constructor Called");
    }

    
    Car(Car c) {
        super(c);

        this.seats = c.seats;
        this.ac = c.ac;

        System.out.println("Car Copy Constructor Called");
    }

    
    double calculateRent(int days) {
        double rent = rentPerDay * days;

        if (ac) {
            rent = rent + (rent * 10 / 100);
        }

        return rent;
    }

    
    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC Available: " + ac);
    }
}

public class Vechicalrental {
    public static void main(String[] args) {

        
        System.out.println("\n--- FULL DETAILS ---");

        Car c1 = new Car("TN57AB1234", "Toyota", 1000, 5, true);

        c1.display();

        System.out.println("Total Rent for 5 Days: " +
                           c1.calculateRent(5));

        
        System.out.println("\n--- PLACEHOLDER CAR ---");

        Car c2 = new Car();
        c2.display();

        
        System.out.println("\n--- CLONE CAR ---");

        Car c3 = new Car(c1);
        c3.display();

        System.out.println("Total Rent for 3 Days: " +
                           c3.calculateRent(3));
    }
}