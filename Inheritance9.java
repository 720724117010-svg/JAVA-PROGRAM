class Notification {
    String recipient, message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("To: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String r, String m, String subject, boolean attachment) {
        super(r, m);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification copy() {
        return new EmailNotification(recipient, message, subject, attachment);
    }

    void send() {
        System.out.println("EMAIL: " + subject);
        super.send();
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String r, String m, String phone, int limit) {
        super(r, m);
        this.phone = phone;
        this.limit = limit;
    }

    void send() {
        String msg = message;

        if (msg.length() > limit)
            msg = msg.substring(0, limit);

        System.out.println("SMS: " + phone);
        System.out.println("Message: " + msg);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String r, String m, String deviceId, String priority) {
        super(r, m);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    void send() {
        System.out.println("PUSH: " + deviceId);
        super.send();
    }
}

public class Inheritance9 {
    public static void main(String[] args) {
        String msg = "Your order has been shipped successfully";

        EmailNotification e =
            new EmailNotification("Arun", msg, "Order Update", false);

        SMSNotification s =
            new SMSNotification("Arun", msg, "9876543210", 20);

        PushNotification p =
            new PushNotification("Arun", msg, "Device101", "High");

        e.send();
        System.out.println();

        s.send();
        System.out.println();

        p.send();
        System.out.println();

        // Copy keeps the email-specific details too.
        EmailNotification e2 = e.copy();
        e2.send();
    }
}