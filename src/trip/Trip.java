package trip;

import interfaces.FareStrategy;
import interfaces.InstantPayable;
import interfaces.Notifier;

import java.util.List;

public class Trip {
    private final double distance;
    private final double time;
    private final String user;
    private final FareStrategy fareStrategy;
    private final List<Notifier> notifiers;
    private final InstantPayable instantPayable;

    public Trip(double distance, double time, String user,FareStrategy fareStrategy,List<Notifier> notifiers,InstantPayable instantPayable) {
        this.distance = distance;
        this.time = time;
        this.user = user;
        this.fareStrategy = fareStrategy;
        this.notifiers = notifiers;
        this.instantPayable = instantPayable;
    }

    public double getDistance() { return distance; }
    public double getTime() { return time; }
    public String getUser() { return user; }
    public FareStrategy getFareStrategy() { return fareStrategy; }
    public List<Notifier> getNotifiers() { return notifiers; }
    public InstantPayable getInstantPayable() { return instantPayable; }
}
