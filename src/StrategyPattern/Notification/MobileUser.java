package StrategyPattern.Notification;

import StrategyPattern.messageTypes.sms;

public class MobileUser extends NotificationContext{
    public MobileUser(){
        super(new sms());
    }
}
