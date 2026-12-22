
abstract class Payment {

    final int transactionId;
    double amount;

    Payment(int transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Validated");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    abstract void processPayment();

    void display() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: " + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Processing Credit Card Payment");
    }
}

class UPI extends Payment {

    UPI(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Processing UPI Payment");
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Processing Net Banking Payment");
    }
}

class Q6_ECommercePayGateway {
    public static void main(String[] args) {

        CreditCard c = new CreditCard(101, 5000);

        UPI u = new UPI(102, 2000);

        NetBanking n = new NetBanking(103, 3000);

        System.out.println("CREDIT CARD");
        c.display();
        c.validateTransaction();
        c.processPayment();

        System.out.println();

        System.out.println("UPI");
        u.display();
        u.validateTransaction();
        u.processPayment();

        System.out.println();

        System.out.println("NET BANKING");
        n.display();
        n.validateTransaction();
        n.processPayment();
    }
}