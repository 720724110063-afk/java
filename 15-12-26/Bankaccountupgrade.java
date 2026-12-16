class BankAccount {
    int accountNo;
    String name;
    double balance;

    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minBalance;

    SavingsAccount(int no, String name, double balance,
                   double rate, double min) {
        super(no, name, balance);
        interestRate = rate;
        minBalance = min;
    }

    SavingsAccount(BankAccount b, double rate, double min) {
        super(b.accountNo, b.name, b.balance);
        interestRate = rate;
        minBalance = min;
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Required!");
        }
    }

    void creditInterest() {
        balance += balance * interestRate / 100;
    }

    void display() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class Bankaccountupgrade {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(101, "Gokul", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 2000);

        s.withdraw(3000);  // Successful
        s.withdraw(6000);  // Rejected

        s.creditInterest();

        s.display();
    }
}
