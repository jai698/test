package StrategyPattern.persontypes;

import StrategyPattern.planStrategy.HardPlanStrategy;

public class slim extends Person {

    public slim(){
        super(new HardPlanStrategy());
    }

}
