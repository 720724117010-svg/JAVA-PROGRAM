 class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) throws java.io.IOException {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) throws java.io.IOException {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Minimum balance of Rs.5000 must be maintained");
        }
        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) throws java.io.IOException {
        if (amount <= balance + 50000) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) throws java.io.IOException {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            System.out.println("Withdrawal successful with Rs.2000 additional benefit");
        } else {
            System.out.println("Withdrawal limit exceeded");
        }
        return balance;
    }
}

public class Overriding2 {
    public static void main(String[] args) throws java.io.IOException {

        BankAccount b;

        b = new SavingsAccount(118, 20000);
        System.out.println("Savings Account");
        System.out.println("Account Number: " + b.accountNumber);
        System.out.println("Remaining Balance: Rs." + b.withdraw(10000));

        System.out.println();

        b = new CurrentAccount(124, 30000);
        System.out.println("Current Account");
        System.out.println("Account Number: " + b.accountNumber);
        System.out.println("Remaining Balance: Rs." + b.withdraw(60000));

        System.out.println();

        b = new SeniorCitizenAccount(135, 15000);
        System.out.println("Senior Citizen Account");
        System.out.println("Account Number: " + b.accountNumber);
        System.out.println("Remaining Balance: Rs." + b.withdraw(16000));
    }
}

