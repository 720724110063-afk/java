class Bankaccmanagement {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    Bankaccmanagement(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount: " + calculateInterest());
        System.out.println("------------------------");
    }

    double calculateInterest() {
        return (balance * interestRate) / 100;
    }

    static void changeInterestRate(double newRate) {
        interestRate = newRate;
    }

    public static void main(String[] args) {

        Bankaccmanagement a1 = new Bankaccmanagement(101, 50000);
        Bankaccmanagement a2 = new Bankaccmanagement(102, 80000);
        Bankaccmanagement a3 = new Bankaccmanagement(103, 100000);

        System.out.println("Before Changing Interest Rate");
        a1.display();
        a2.display();
        a3.display();

        Bankaccmanagement.changeInterestRate(8.0);

        System.out.println("After Changing Interest Rate");
        a1.display();
        a2.display();
        a3.display();
    }
}
