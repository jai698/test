package StrategyPattern.persontypes;

public class Obese extends Person {
    public Obese() {
        super(new StrategyPattern.planStrategy.EasyPlanStrategy());
    }

}
