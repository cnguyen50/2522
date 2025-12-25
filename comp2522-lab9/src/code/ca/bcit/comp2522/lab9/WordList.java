package ca.bcit.comp2522.lab9;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads country names from a file.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class WordList
{
    private final Path countriesPath;

    /**
     * Constructs a WordList and initializes the file path.
     */
    public WordList()
    {
        countriesPath = Paths.get("data", "countries.txt");
    }

    /**
     * Reads all countries from the file.
     *
     * @return list of formatted country names
     */
    public List<String> loadCountries()
    {
        final List<String> countries;
        countries = new ArrayList<>();

        try(BufferedReader reader = Files.newBufferedReader(countriesPath))
        {
            String line;

            while((line = reader.readLine()) != null)
            {
                line = line.trim().toLowerCase();
                countries.add(line);
            }
        }
        catch(final IOException e)
        {
            e.printStackTrace();
        }

        return countries;
    }

}
