package StrategyPattern.Notification;

import StrategyPattern.messageTypes.email;

public class OfficeUser extends NotificationContext{

    public OfficeUser() {
        super(new email());
    }
}
