package fare;

import interfaces.FareStrategy;

public class AirportFareStrategy implements FareStrategy {
    @Override
    public double calculateFare(double distance, double time) {
        return (5 + (2 * distance) + (3 * time));
    }
}
