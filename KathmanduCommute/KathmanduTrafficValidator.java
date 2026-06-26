package KathmanduCommute;

public class KathmanduTrafficValidator
        implements RouteValidator {

    @Override
    public boolean isValidCommuteRoute(
            String origin,
            String destination,
            double distanceKm)
            throws InvalidRouteException {

        if (origin.equalsIgnoreCase(destination)) {

            throw new SameLocationException("Starting point and destination cannot be identical.");
        }

        if (distanceKm < 0.1 || distanceKm > 30) {

            throw new InvalidRouteException("Distance of "+ distanceKm + " km is outside the valid range.");
        }
        return true;
    }

    public static void main(String[] args) {

        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();

        try {

            validator.isValidCommuteRoute( "Thankot", "Thankot", 0.1);

            validator.isValidCommuteRoute("Gwarko", "Budhanilkantha", 20);

            validator.isValidCommuteRoute( "Sanepa", "Baneshwor", 30);

            System.out.println("Validation completed.");
        }
        catch (SameLocationException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidRouteException e) {
            System.out.println(e.getMessage());
        }
    }
}

class SameLocationException
        extends InvalidRouteException {

    public SameLocationException(String message) {
        super(message);
    }
}