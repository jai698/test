package StrategyPattern.planStrategy;

import StrategyPattern.strategyInterface.GymPlanStrategy;

public class HardPlanStrategy implements GymPlanStrategy {
    @Override
    public String getPlan() {
        return "This is a hard gym plan for advanced individuals.";
    }
}
