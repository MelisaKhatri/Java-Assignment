package KathmanduCommute;

public class CommutePlanner {

    public static void organizeTrip(
            String source,
            String destination,
            RouteValidator validator,
            NavigationService service) {

        System.out.println("Preparing travel from " + source + " to " + destination + "...");

        try {
            service.navigate(source, destination, validator);
        }
        catch (NavigationFailedException e) {
            System.out.println("Travel Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        RouteValidator validator = new KathmanduTrafficValidator();

        NavigationService gps = new GPSNavigationModule();

        organizeTrip("Koteshwor", "Kalanki", validator, gps);

        organizeTrip("Balaju", "Balaju", validator, gps);

        organizeTrip("Kalanki", "Chabahil", validator, gps);
    }
}