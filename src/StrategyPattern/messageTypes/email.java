package StrategyPattern.messageTypes;

import StrategyPattern.strategyInterface.MessageStrategy;

public class email implements MessageStrategy {

    @Override
    public String getMessage() {
        return "Sending email message";
    }
}
