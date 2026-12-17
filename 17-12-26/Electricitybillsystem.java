class Electricitybillsystem {

    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    Electricitybillsystem(int number, double u) {
        consumerNumber = number;
        units = u;
    }

    double calculateBill() {
        return units * pricePerUnit;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Price Per Unit: Rs." + pricePerUnit);
        System.out.println("Bill Amount: Rs." + calculateBill());
        System.out.println("-------------------------");
    }

    static void changeRate(double newRate) {
        pricePerUnit = newRate;
    }

    static double calculateBillForUnits(double units) {
        return units * pricePerUnit;
    }

    public static void main(String[] args) {

        Electricitybillsystem c1 =
            new Electricitybillsystem(101, 100);

        Electricitybillsystem c2 =
            new Electricitybillsystem(102, 200);

        Electricitybillsystem c3 =
            new Electricitybillsystem(103, 150);

        System.out.println("Before Changing Electricity Rate");

        c1.display();
        c2.display();
        c3.display();

        Electricitybillsystem.changeRate(7.00);

        System.out.println("After Changing Electricity Rate");

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Bill Without Creating Object: Rs."
            + Electricitybillsystem.calculateBillForUnits(50));
    }
}
