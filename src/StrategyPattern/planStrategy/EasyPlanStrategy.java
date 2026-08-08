package StrategyPattern.planStrategy;

import StrategyPattern.strategyInterface.GymPlanStrategy;

public class EasyPlanStrategy implements GymPlanStrategy {
    @Override
    public String getPlan() {
        return "Easy Plan: 3 days a week, 30 minutes per session.";
    }
}
