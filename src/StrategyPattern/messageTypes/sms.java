package StrategyPattern.messageTypes;

import StrategyPattern.strategyInterface.MessageStrategy;

public class sms implements MessageStrategy {
    @Override
    public String getMessage() {
        return "Sending SMS message";
    }
}
