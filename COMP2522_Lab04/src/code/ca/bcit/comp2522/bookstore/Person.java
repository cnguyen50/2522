package ca.bcit.comp2522.bookstore;

/**
 * Represents a person with a name, date of birth
 * and optional date of death.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class Person
    implements Comparable<Person>,
    Printable,
    Reversible
{
    // Constants for comparison logic
    private static final int OLDER_IS_LARGER    = 1;
    private static final int YOUNGER_IS_SMALLER = -1;
    private static final int SAME_AGE           = 0;
    private static final int BEFORE             = -1;
    private static final int AFTER              = 1;

    private final Date dateOfBirth;
    private final Date dateOfDeath;
    private final Name name;

    /**
     * Constructs a Person with a name, birthdate,
     * and optional death date.
     *
     * @param name        the name
     * @param dateOfBirth the date of birth
     * @param dateOfDeath the date of death
     */
    public Person(final Name name,
                  final Date dateOfBirth,
                  final Date dateOfDeath)
    {
        validateName(name);
        validateDateOfBirth(dateOfBirth);

        this.name        = name;
        this.dateOfBirth = dateOfBirth;
        this.dateOfDeath = dateOfDeath;
    }

    /**
     * Validates the name.
     *
     * @param name the name
     */
    private static void validateName(final Name name)
    {
        if (name == null)
        {
            throw new IllegalArgumentException("Name cannot be null");
        }
    }

    /**
     * Validates the date of birth.
     *
     * @param dateOfBirth the date of birth
     */
    private static void validateDateOfBirth(final Date dateOfBirth)
    {
        if (dateOfBirth == null)
        {
            throw new IllegalArgumentException("Date of birth cannot be null");
        }
    }

    /**
     * Returns name.
     *
     * @return the name
     */
    public Name getName()
    {
        return name;
    }

    /**
     * Returns date of birth.
     *
     * @return the date of birth
     */
    public Date getDateOfBirth()
    {
        return dateOfBirth;
    }

    /**
     * Returns date of death.
     *
     * @return the date of death
     */
    public Date getDateOfDeath()
    {
        return dateOfDeath;
    }

    /**
     * Displays a person's information.
     */
    @Override
    public void display()
    {
        final StringBuilder builder;

        builder = new StringBuilder();

        builder.append("Name: ")
            .append(name.getFirst())
            .append(" ")
            .append(name.getLast())
            .append(", Date of Birth: ")
            .append(dateOfBirth);

        if (dateOfDeath != null)
        {
            builder.append(", Date of Death: ")
                .append(dateOfDeath);
        }

        System.out.println(builder);
    }

    /**
     * Prints the person's name in reverse order.
     */
    @Override
    public void backward()
    {
        final String fullName;
        final StringBuilder builder;

        fullName = name.getFirst() + " " + name.getLast();
        builder  = new StringBuilder(fullName);

        System.out.println("Reversed name: " + builder.reverse());
    }

    /**
     * Compares two people based on their birthdates.
     *
     * @param that the other person to compare
     * @return a comparison value indicating order
     */
    @Override
    public int compareTo(final Person that)
    {
        final int birthDateComparison;
        birthDateComparison = dateOfBirth.compareTo(that.dateOfBirth);

        if (birthDateComparison == BEFORE)
        {
            return OLDER_IS_LARGER;
        }
        else if (birthDateComparison == AFTER)
        {
            return YOUNGER_IS_SMALLER;
        }
        else
        {
            return SAME_AGE;
        }
    }

}
