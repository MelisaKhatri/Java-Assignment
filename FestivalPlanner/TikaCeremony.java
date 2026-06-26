package FestivalPlanner;

public class TikaCeremony extends FestivalActivity {

    int guestCount;
    String seniorMember;

    public TikaCeremony(double cost,
                        int guestCount,
                        String seniorMember) {

        super("Dashain Tika Ceremony", cost);

        this.guestCount = guestCount;
        this.seniorMember = seniorMember;
    }

    public static void main(String[] args) {

        TikaCeremony[] ceremonies = {

                new TikaCeremony(
                        55000,
                        4,
                        "Hari Adhikari"),

                new TikaCeremony(
                        5000,
                        6,
                        null),

                new TikaCeremony(
                        25000,
                        8,
                        "Maya Adhikari")
        };

        for (TikaCeremony t : ceremonies) {

            try {
                t.displayOverview();
                t.planActivity();
            }
            catch (InvalidGuestCountException e) {
                System.out.println(e.getMessage());
            }
            catch (BudgetExceededException e) {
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

        if (guestCount < 5) {
            throw new InvalidGuestCountException(
                    "Guest number is too low for the celebration.");
        }

        if (estimatedCost >= 50000) {
            throw new BudgetExceededException(
                    "Festival expenses exceed the allowed budget.");
        }

        System.out.println(
                activityName +
                " led by "
                + seniorMember +
                " successfully arranged for "
                + guestCount +
                " guests.");
    }
}

class InvalidGuestCountException
        extends FestivalPlanningException {

    public InvalidGuestCountException(String message) {
        super(message);
    }
}

class BudgetExceededException
        extends FestivalPlanningException {

    public BudgetExceededException(String message) {
        super(message);
    }
}