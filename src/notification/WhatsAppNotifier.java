package notification;

import interfaces.Notifier;

public class WhatsAppNotifier implements Notifier {
    @Override
    public void send(String message, String user) {
        System.out.println("Sending WhatsApp message to " + user + ": " + message);
    }
}
