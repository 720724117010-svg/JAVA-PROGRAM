
class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Overriding4 {

    static void notifyEmployee(Notification n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        notifyEmployee(n, "Meeting at 10 AM");

        n = new SMSNotification();
        notifyEmployee(n, "Your OTP is 1234");

        n = new PushNotification();
        notifyEmployee(n, "New assignment available");
    }
}
