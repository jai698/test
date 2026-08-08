package StrategyPattern.messageTypes;

import StrategyPattern.strategyInterface.MessageStrategy;

public class push implements MessageStrategy {

    @Override
    public String getMessage() {
        return "Sending push notification message";
    }
}
