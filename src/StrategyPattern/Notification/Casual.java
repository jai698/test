package StrategyPattern.Notification;

import StrategyPattern.messageTypes.push;

public class Casual extends NotificationContext{
    public Casual() {
        super(new push());
    }
}
