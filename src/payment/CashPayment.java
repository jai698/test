package payment;

import interfaces.InstantPayable;

public class CashPayment implements InstantPayable {
    @Override
    public void payNow(double amount) {
        System.out.println("Paying " + amount + " in cash.");
    }
}
