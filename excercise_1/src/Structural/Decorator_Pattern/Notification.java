package Structural.Decorator_Pattern;

interface Notifier {
    void send(String message);
}

class BaseNotifier implements Notifier {
    public void send(String message) {
        System.out.println("Base notification: " + message);
    }
}

abstract class NotifierDecorator implements Notifier {
    protected Notifier wrappedNotifier;

    public NotifierDecorator(Notifier notifier) {
        this.wrappedNotifier = notifier;
    }

    public void send(String message) {
        wrappedNotifier.send(message);
    }
}

class EmailDecorator extends NotifierDecorator {
    public EmailDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("-> Sent notification via Email.");
    }
}

class SMSDecorator extends NotifierDecorator {
    public SMSDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("-> Sent notification via SMS.");
    }
}

public class Notification {
    public static void main(String[] args) {
        Notifier notifier = new BaseNotifier();

        System.out.println("--- Sending notification via Email only ---");
        Notifier emailNotifier = new EmailDecorator(notifier);
        emailNotifier.send("Your package has been shipped.");

        System.out.println("\n--- Sending notification via Email AND SMS ---");
        Notifier multiChannelNotifier = new SMSDecorator(emailNotifier);
        multiChannelNotifier.send("Your subscription is expiring soon.");
    }
}