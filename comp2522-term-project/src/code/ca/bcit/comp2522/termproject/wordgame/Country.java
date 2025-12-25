package ca.bcit.comp2522.termproject.wordgame;

/**
 * Represents a country.
 *
 * @author Calvin Nguyen
 * @version 1.0
 */
public final class Country
{
    private final String   name;
    private final String   capitalCityName;
    private final String[] facts;

    /**
     * Constructs a Country.
     *
     * @param name            the country's name
     * @param capitalCityName the name of the capital city
     * @param facts           facts about the country
     */
    public Country(final String name,
                   final String capitalCityName,
                   final String[] facts)
    {
        this.name = name;
        this.capitalCityName = capitalCityName;
        this.facts = facts;
    }

    /**
     * Gets the country's name.
     *
     * @return the country's name
     */
    public String getName()
    {
        return name;
    }

    /**
     * Gets the capital city name.
     *
     * @return the capital city name
     */
    public String getCapitalCityName()
    {
        return capitalCityName;
    }

    /**
     * Gets the array of facts.
     *
     * @return the array of facts
     */
    public String[] getFacts()
    {
        return facts;
    }
}
