package notification;

import interfaces.Notifier;

public class SmsNotifier implements Notifier {
    @Override
    public void send(String message, String user) {
        System.out.println("Sending SMS to " + user + ": " + message);
    }
}
