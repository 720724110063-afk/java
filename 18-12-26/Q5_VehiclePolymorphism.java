class Vehicle {
    protected void startEngine() {
        System.out.println("Starting a general vehicle.");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("General vehicle details.");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle service completed.");
    }
}

class PetrolCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started.");
    }

    @Override
    public double calculateMileage() {
        return 18.5; // km/litre
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol car: " + calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {
    @Override
    protected void startEngine() {
        System.out.println("Electric motor activated.");
    }

    @Override
    public double calculateMileage() {
        return 6.2; // km/kWh
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric car: " + calculateMileage() + " km/kWh");
    }
}

class HybridCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Hybrid petrol engine and electric motor ready.");
    }

    @Override
    public double calculateMileage() {
        return 25.0; // illustrative combined figure
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid car: " + calculateMileage() + " km/litre (illustrative)");
    }
}

public class Q5_VehiclePolymorphism {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new PetrolCar(),
            new ElectricCar(),
            new HybridCar()
        };

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayVehicleDetails();
            v.serviceVehicle();
            System.out.println();
        }

        System.out.println("Overriding rule examples:");
        System.out.println("1. protected base -> private derived: invalid (narrower access).");
        System.out.println("2. protected base -> public derived: valid (wider access).");
        System.out.println("3. public base -> protected derived: invalid (narrower access).");
        System.out.println("4. final base method -> overridden method: invalid.");
    }
}

/*
The serviceVehicle() method is final, so subclasses cannot override it.
The subclasses may inherit and call it.
*/
