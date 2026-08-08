import StrategyPattern.Notification.Casual;
import StrategyPattern.Notification.MobileUser;
import StrategyPattern.Notification.NotificationContext;
import StrategyPattern.Notification.OfficeUser;
import StrategyPattern.persontypes.Fit;
import StrategyPattern.persontypes.Obese;
import StrategyPattern.persontypes.Person;
import StrategyPattern.persontypes.slim;
import fare.SurgeFareStrategy;
import notification.EmailNotifier;
import notification.SmsNotifier;
import payment.UpiPayment;
import trip.Trip;
import trip.TripService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
//        Trip trip = new Trip(
//                10, 15, "Gaurav",
//                new SurgeFareStrategy(),
//                List.of(new EmailNotifier(), new SmsNotifier()),
//                new UpiPayment()
//        );
//
//        TripService tripService = new TripService();
//        tripService.completeTrip(trip);
//        Person p1 = new slim();
//        Person p2 = new Obese();
//        Person p3 = new Fit();
//        System.out.println(p1.getGymPlan());
//        System.out.println(p2.getGymPlan());
//        System.out.println(p3.getGymPlan());

        NotificationContext casualUser = new Casual();
        NotificationContext pro = new OfficeUser();
        NotificationContext mobileUser = new MobileUser();
        System.out.println(casualUser.sendMessage());
        System.out.println(pro.sendMessage());
        System.out.println(mobileUser.sendMessage());

    }
}