package fare;

import interfaces.FareStrategy;

public class NormalFareStrategy implements FareStrategy {
    @Override
    public double calculateFare(double distance, double time) {
        return (1 + (2 * distance) + (3 * time));
    }
}
