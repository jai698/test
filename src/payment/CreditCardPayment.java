package payment;

import interfaces.InstantPayable;
import interfaces.Refundable;

public class CreditCardPayment implements Refundable, InstantPayable {
    @Override
    public void refund(double amount) {
        System.out.println("Refunding " + amount + " to credit card.");
    }
    @Override
    public void payNow(double amount) {
        System.out.println("Paying " + amount + " using credit card.");
    }
}
