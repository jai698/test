package StrategyPattern.persontypes;

import StrategyPattern.strategyInterface.GymPlanStrategy;

public class Person {
    public GymPlanStrategy gymPlanStrategy;

    Person(GymPlanStrategy gymPlanStrategy) {
        this.gymPlanStrategy = gymPlanStrategy;
    }

    public String getGymPlan() {
        return gymPlanStrategy.getPlan();
    }

}
