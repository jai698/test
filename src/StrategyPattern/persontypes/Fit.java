package StrategyPattern.persontypes;

public class Fit extends Person {

    public Fit() {
        super(new StrategyPattern.planStrategy.EasyPlanStrategy());
    }

}
