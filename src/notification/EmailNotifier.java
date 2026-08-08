package notification;

import interfaces.Notifier;

public class EmailNotifier implements Notifier {
    @Override
    public void send(String message, String user) {
        System.out.println("Sending email to " + user + ": " + message);
    }
}
