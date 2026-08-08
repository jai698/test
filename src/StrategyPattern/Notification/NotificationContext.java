package StrategyPattern.Notification;

import StrategyPattern.strategyInterface.MessageStrategy;

public class NotificationContext {
    MessageStrategy messageStrategy;

    public NotificationContext(MessageStrategy messageStrategy) {
        this.messageStrategy = messageStrategy;
    }

    public String sendMessage() {
        return messageStrategy.getMessage();
    }
}
