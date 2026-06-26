package FestivalPlanner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DashainFestivalPlanner {

    public static void runFestivalActivities(
            List<FestivalActivity> activityList) {

        for (FestivalActivity fest : activityList) {

            System.out.println();
            System.out.println("Festival Activity Details");

            fest.displayOverview();

            try {
                fest.planActivity();
            }
            catch (InvalidGuestCountException e) {
                System.out.println("Guest Issue: " + e.getMessage());
            }
            catch (BudgetExceededException e) {
                System.out.println("Budget Issue: " + e.getMessage());
            }
            catch (NoRouteException e) {
                System.out.println("Route Issue: " + e.getMessage());
            }
            catch (FestivalPlanningException e) {
                System.out.println("Festival Error: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {

        List<FestivalActivity> activityList =new ArrayList<>();

        activityList.add(new TikaCeremony(1200, 8, "Ramesh Sharma"));

        activityList.add( new TikaCeremony(2500, 35, null));

        activityList.add( new TikaCeremony(32000, 2, "Sita Sharma"));

        activityList.add( new DeusiBhailo( 5000, Arrays.asList("Kalanki", "Baneshwor", "Maitidevi"), 10));

        activityList.add(
                new DeusiBhailo( 4500, new ArrayList<>(), 6));

        activityList.add(
                new DeusiBhailo( 18000, Arrays.asList("Baneshwor"), 2));

        runFestivalActivities(activityList);
    }
}