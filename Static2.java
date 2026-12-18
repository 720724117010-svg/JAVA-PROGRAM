class BankAccount {
    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int acc, double bal) {
        accountNumber = acc;
        balance = bal;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    static void setInterestRate(double rate) {
        interestRate = rate;
    }

    static void calculateInterest(double balance) {
        double interest = balance * interestRate / 100;
        System.out.println("Interest: " + interest);
    }
}

public class Static2 {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(145, 50000);
        BankAccount b2 = new BankAccount(189, 70000);

        System.out.println("Initial Interest Rate: " + BankAccount.interestRate);

        b1.display();
        BankAccount.calculateInterest(b1.balance);

        b2.display();
        BankAccount.calculateInterest(b2.balance);

        BankAccount.setInterestRate(8.0);

        System.out.println("\nUpdated Interest Rate: " + BankAccount.interestRate);

        BankAccount.calculateInterest(b1.balance);
        BankAccount.calculateInterest(b2.balance);
    }
}