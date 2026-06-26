package NepalTourismBoard;

import java.util.List;

public interface DataProcessor
{
    List<String> process(List<String> rawData)
            throws DataProcessingException;
}

class DataProcessingException
        extends DataSourceAccessException
{
    public DataProcessingException(String message)
    {
        super(message);
    }
}