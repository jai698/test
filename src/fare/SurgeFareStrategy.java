package fare;

import interfaces.FareStrategy;

public class SurgeFareStrategy implements FareStrategy {
    @Override
    public double calculateFare(double distance, double time) {
        return (3 + (2 * distance) + (3 * time));
    }
}
