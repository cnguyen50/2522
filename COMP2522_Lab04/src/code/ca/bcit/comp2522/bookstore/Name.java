package ca.bcit.comp2522.bookstore;

/**
 * Handles first and last name with validation.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class Name
    implements Printable
{
    private static final int MAX_CHAR_LENGTH = 50;

    private final String first;
    private final String last;

    /**
     * Constructs a Name object with specified first and last names.
     *
     * @param first the first name
     * @param last  the last name
     */
    public Name(final String first,
                final String last)
    {
        validateName(first);
        validateName(last);

        this.first = first.trim();
        this.last  = last.trim();
    }

    /**
     * Validates name input.
     *
     * @param name the name to validate
     */
    private static void validateName(final String name)
    {
        if (name == null || name.isBlank())
        {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }

        if (name.length() > MAX_CHAR_LENGTH)
        {
            throw new IllegalArgumentException("Name cannot exceed the maximum length of "
                + MAX_CHAR_LENGTH);
        }
    }

    /**
     * Retrieves the first name.
     *
     * @return the first name
     */
    public String getFirst()
    {
        return first;
    }

    /**
     * Retrieves the last name.
     *
     * @return the last name
     */
    public String getLast()
    {
        return last;
    }

    /**
     * Displays the full name by implementing Printable interface
     */
    @Override
    public void display()
    {
        System.out.println("Name: " + first + " " + last);
    }
}
