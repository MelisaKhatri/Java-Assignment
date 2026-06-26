package NepalTourismBoard;

import java.util.ArrayList;
import java.util.List;

public class AirportArrivalDataSource
        extends TouristDataSource
{
    public AirportArrivalDataSource()
    {
        super("Tribhuvan Airport Arrivals");
    }

    @Override
    public List<String> fetchData()
            throws DataSourceAccessException
    {
        try
        {
            if(sourceName.startsWith("Tribhuvan")
                    && Math.random() < 0.3)
            {
                throw new ConnectionLostException(
                        "Airport data connection lost! Maybe a pigeon sat on the antenna?");
            }

            List<String> data = new ArrayList<>();

            data.add("Airport: Tribhuvan International");
            data.add("Visitor:Atya, Nepal ");
            data.add("Visitor: Emily , UK");

            return data;
        }
        catch(ConnectionLostException e)
        {
            throw new DataSourceAccessException(
                    "Unable to fetch airport data.", e);
        }
    }
}

class ConnectionLostException extends Exception
{
    public ConnectionLostException(String message)
    {
        super(message);
    }
}