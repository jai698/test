package trip;

public class TripService {

    public void completeTrip(Trip trip) {
        double fare = trip.getFareStrategy()
                .calculateFare(trip.getDistance(), trip.getTime());

        trip.getInstantPayable().payNow(fare);

        String message = "Your trip fare is ₹" + fare;
        for (var notifier : trip.getNotifiers()) {
            notifier.send(message, trip.getUser());
        }
    }
}