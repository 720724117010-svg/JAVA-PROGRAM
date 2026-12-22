abstract class Payment {

    private final String transactionId;
    protected double amount;

    Payment(String transactionId, double amount) {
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

    void displayDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: Rs." + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing Credit Card Payment");
    }
}

class UPI extends Payment {

    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI Payment");
    }
}

class NetBanking extends Payment {

    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing Net Banking Payment");
    }
}

public class Abstract6 {

    public static void main(String[] args) {

        CreditCard c1 = new CreditCard("TXN101", 5000);
        UPI u1 = new UPI("TXN102", 2000);
        NetBanking n1 = new NetBanking("TXN103", 3000);

        System.out.println("Credit Card Payment:");
        c1.displayDetails();
        c1.validateTransaction();
        c1.processPayment();

        System.out.println("\nUPI Payment:");
        u1.displayDetails();
        u1.validateTransaction();
        u1.processPayment();

        System.out.println("\nNet Banking Payment:");
        n1.displayDetails();
        n1.validateTransaction();
        n1.processPayment();
    }
}
