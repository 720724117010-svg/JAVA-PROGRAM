abstract class Account {

    static final double MIN_BALANCE = 1000;

    private final int accountNumber;
    protected double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class Abstract2 {

    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(101, 5000);

        System.out.println("Savings Account:");
        s1.deposit(2000);
        s1.withdraw(3000);
        s1.displayBalance();

        System.out.println("\nCurrent Account:");
        CurrentAccount c1 = new CurrentAccount(102, 10000);
        c1.deposit(3000);
        c1.withdraw(5000);
        c1.displayBalance();
    }
}
