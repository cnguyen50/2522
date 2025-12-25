package ca.bcit.comp2522.termproject.wordgame;

import java.util.HashMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the world of countries.
 *
 * @author Calvin Nguyen
 * @version 1.0
 */
public final class World
{
    private static final int    FACT_COUNT         = 3;
    private static final int    COUNTRY_NAME_INDEX = 0;
    private static final int    CAPITAL_NAME_INDEX = 1;
    private static final int    COUNTRY_PARTS      = 2;
    private static final char   FIRST_LETTER       = 'a';
    private static final char   LAST_LETTER        = 'z';
    private static final String DELIMITER          = ":";
    private static final String DATA_PATH_PREFIX   = "src/data/";

    private final Map<String, Country> countries;
    private final Random               random;

    /**
     * Constructs a World.
     */
    public World()
    {
        countries = new HashMap<>();
        random = new Random();
        loadAllFiles();
    }

    /**
     * Loads all files.
     */
    private void loadAllFiles()
    {
        for(char letter = FIRST_LETTER; letter <= LAST_LETTER; letter++)
        {
            final String fileName;
            fileName = DATA_PATH_PREFIX + letter + ".txt";
            loadFile(fileName);
        }
    }

    /**
     * Loads a file.
     *
     * @param fileName the file name
     */
    private void loadFile(final String fileName)
    {
        final File file;
        file = new File(fileName);

        if(!file.exists())
        {
            return;
        }

        try(final Scanner scanner = new Scanner(file))
        {
            while(scanner.hasNextLine())
            {
                final String headerLine;
                headerLine = scanner.nextLine().trim();

                if(headerLine.isEmpty())
                {
                    continue;
                }

                if(!headerLine.contains(DELIMITER))
                {
                    System.out.println("Error loading country file: " + fileName);
                    System.out.println("Line: " + headerLine);
                    return;
                }

                final String[] parts;
                parts = headerLine.split(DELIMITER);

                if(parts.length != COUNTRY_PARTS)
                {
                    System.out.println("Error loading header format: " + fileName);
                    return;
                }

                final String name;
                final String capital;
                name = parts[COUNTRY_NAME_INDEX].trim();
                capital = parts[CAPITAL_NAME_INDEX].trim();

                final String[] facts;
                facts = new String[FACT_COUNT];

                for(int i = 0; i < FACT_COUNT; i++)
                {
                    if(!scanner.hasNextLine())
                    {
                        System.out.println("Missing fact from: " + fileName);
                        return;
                    }
                    facts[i] = scanner.nextLine().trim();
                }

                final Country country;
                country = new Country(name, capital, facts);
                countries.put(name, country);
            }
        }
        catch(final FileNotFoundException e)
        {
            System.out.println("File not found: " + fileName);
        }
    }

    /**
     * Gets a country by its name.
     *
     * @param name the country's name
     * @return the matching country
     */
    public Country getCountryByName(final String name)
    {
        return countries.get(name);
    }

    /**
     * Gets a country by its capital city.
     *
     * @param capital the capital city name
     * @return the matching capital city
     */
    public Country getCountryByCapital(final String capital)
    {
        for(final Country country : countries.values())
        {
            if(country.getCapitalCityName().equalsIgnoreCase(capital))
            {
                return country;
            }
        }
        return null;
    }

    /**
     * Gets a country by a fact.
     *
     * @param fact the country's fact
     * @return the matching country
     */
    public Country getCountryByFact(final String fact)
    {
        for(final Country country : countries.values())
        {
            final String[] facts;
            facts = country.getFacts();

            for(int i = 0; i < FACT_COUNT; i++)
            {
                if(facts[i].equalsIgnoreCase(fact))
                {
                    return country;
                }
            }
        }
        return null;
    }

    /**
     * Gets a random country.
     *
     * @return a random country
     */
    public Country getRandomCountry()
    {
        final List<Country> list;
        list = new ArrayList<>(countries.values());

        if(list.isEmpty())
        {
            return null;
        }

        final int index;
        index = random.nextInt(list.size());

        return list.get(index);
    }
}
