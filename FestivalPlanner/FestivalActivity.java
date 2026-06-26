package FestivalPlanner;

class FestivalPlanningException extends Exception {

    public FestivalPlanningException(String message) {
        super(message);
    }
}

public abstract class FestivalActivity {

    String activityName;
    double estimatedCost;

    public FestivalActivity(String activityName, double estimatedCost) {

        this.activityName = activityName;
        this.estimatedCost = estimatedCost;
    }

    public abstract void planActivity() throws FestivalPlanningException;

    public void displayOverview() {

        System.out.println("Festival Activity : " + activityName);

        System.out.println("Estimated Expense : Rs. " + estimatedCost);
    }
}