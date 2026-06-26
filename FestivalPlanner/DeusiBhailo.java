package FestivalPlanner;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class DeusiBhailo extends FestivalActivity { List<String> routeList;
     int performerCount;

    public DeusiBhailo(double cost,List<String> routeList, int performerCount) {

        super("Deusi Bhailo Event", cost);

        this.routeList = routeList;
        this.performerCount = performerCount;
    }

    public static void main(String[] args) {

        List<String> r1 = Arrays.asList("Kalanki", "Balaju", "Koteshwor");

        List<String> r2 = new ArrayList<>();

        DeusiBhailo[] programs = {

                new DeusiBhailo(28000, r2, 5),

                new DeusiBhailo(42000, r1, 10),

                new DeusiBhailo(70000, r1, 2)
        };

        for (DeusiBhailo d : programs) {

            try {
                d.displayOverview();
                d.planActivity();
            }
            catch (NoRouteException e) {
                System.out.println(e.getMessage());
            }
            catch (FestivalPlanningException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public void planActivity()
            throws FestivalPlanningException {

        if (routeList.isEmpty()) {
            throw new NoRouteException( "No travel routes available for the Deusi program.");
        }

        if (performerCount < 3) {
            throw new FestivalPlanningException( "At least 3 performers are required.");
        }

        System.out.println(activityName + " arranged with "  + performerCount + " performers covering " + routeList.size() + " locations.");
    }
}

class NoRouteException extends FestivalPlanningException {

    public NoRouteException(String message) {
        super(message);
    }
}