class Productinventmanagesys {

    int productId;
    String name;
    double price;

    static double taxPercentage;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded");
        System.out.println("Initial Tax: " + taxPercentage + "%");
        System.out.println("--------------------------");
    }

    Productinventmanagesys(int id, String n, double p) {

        productId = id;
        name = n;
        price = p;
    }

    double calculateFinalPrice() {

        return price + (price * taxPercentage / 100);
    }

    void display() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: Rs." + price);
        System.out.println("Tax Percentage: " + taxPercentage + "%");
        System.out.println("Final Price: Rs." + calculateFinalPrice());
        System.out.println("--------------------------");
    }

    static void changeTax(double newTax) {

        taxPercentage = newTax;
    }

    static double calculatePrice(double price) {

        return price + (price * taxPercentage / 100);
    }

    public static void main(String[] args) {

        Productinventmanagesys p1 =
            new Productinventmanagesys(101, "Laptop", 50000);

        Productinventmanagesys p2 =
            new Productinventmanagesys(102, "Mobile", 20000);

        Productinventmanagesys p3 =
            new Productinventmanagesys(103, "Headphones", 3000);

        System.out.println("Before Tax Revision");

        p1.display();
        p2.display();
        p3.display();

        Productinventmanagesys.changeTax(12.0);

        System.out.println("After Tax Revision");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Price Without Object: Rs."
            + Productinventmanagesys.calculatePrice(1000));
    }
}
