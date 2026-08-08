package StrategyPattern.planStrategy;

import StrategyPattern.strategyInterface.GymPlanStrategy;

public class ModeratePlanStrategy implements GymPlanStrategy {

    @Override
    public String getPlan() {
        return "Moderate Plan: 3 days a week, 45 minutes per session.";
    }

}
