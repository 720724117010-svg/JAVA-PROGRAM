class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minBalance;

    SavingsAccount(BankAccount b, double interestRate, double minBalance) {
        super(b.accountNumber, b.holderName, b.balance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful: " + amount);
        } else {
            System.out.println("Withdrawal rejected: Minimum balance required!");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest credited: " + interest);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

public class Inheritance2 {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(101, "Arun", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 2000);

        s.display();

        s.withdraw(3000);
        s.withdraw(6000);

        s.creditInterest();

        System.out.println("Final Balance: " + s.balance);
    }
}