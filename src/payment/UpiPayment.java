package payment;

import interfaces.InstantPayable;
import interfaces.Refundable;

public class UpiPayment implements Refundable, InstantPayable {
    @Override
    public void refund(double amount) {
        System.out.println("Refunding " + amount + " to UPI");
    }
    @Override
    public void payNow(double amount) {
        System.out.println("Paying " + amount + " using UPI.");
    }
}