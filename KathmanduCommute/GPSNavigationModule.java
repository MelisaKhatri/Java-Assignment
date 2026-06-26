package KathmanduCommute;

public class GPSNavigationModule
        implements NavigationService {

    @Override
    public void navigate(String startPoint, String endPoint, RouteValidator validator)
            throws NavigationFailedException {

        System.out.println(
                "Starting navigation from " + startPoint + " to "+ endPoint + "...");

        if (startPoint.equalsIgnoreCase("Kalanki")) {
            throw new NavigationFailedException( "GPS connection lost near Kalanki.");
        }

        try {

            validator.isValidCommuteRoute( startPoint, endPoint, calculateDistance(startPoint, endPoint));

            System.out.println(
                    "Trip confirmed! Approximate travel time: 25 minutes.");

        }
        catch (SameLocationException e) {
            throw new NavigationFailedException( "Validation Error: " + e.getMessage());
        }
        catch (InvalidRouteException e) {
            throw new NavigationFailedException("Validation Error: " + e.getMessage());
        }
    }

    private double calculateDistance( String start, String end) {
         return 5.0;
    }

    public static void main(String[] args) {

        RouteValidator validator = new KathmanduTrafficValidator();

        GPSNavigationModule gps = new GPSNavigationModule();

        try {

            gps.navigate( "Baneshwor", "Baneshwor", validator);

            gps.navigate( "Budhanilkantha", "Gongabu", validator);

            gps.navigate( "Thankot", "Balaju", validator);
        }
        catch (NavigationFailedException e) {
            System.out.println(e.getMessage());
        }
    }
}