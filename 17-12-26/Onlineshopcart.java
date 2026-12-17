class Onlineshopcart {

    String customerName;
    int cartCount = 0;

    static int totalProducts = 0;

    Onlineshopcart(String name) {
        customerName = name;
    }

    void addProduct(int quantity) {

        cartCount += quantity;

        totalProducts += quantity;

        System.out.println(quantity + " products added to " + customerName + "'s cart");
    }

    void displayCart() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Cart Products: " + cartCount);
        System.out.println("----------------------");
    }

    static void displayTotalProducts() {

        System.out.println("Overall Total Products: " + totalProducts);
    }

    public static void main(String[] args) {

        Onlineshopcart c1 = new Onlineshopcart("Gokul");
        Onlineshopcart c2 = new Onlineshopcart("Arun");
        Onlineshopcart c3 = new Onlineshopcart("Rahul");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        System.out.println("\nIndividual Cart Details");

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        Onlineshopcart.displayTotalProducts();
    }
}