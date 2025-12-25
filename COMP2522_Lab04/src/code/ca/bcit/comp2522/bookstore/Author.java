package ca.bcit.comp2522.bookstore;

/**
 * Represents an author who is also a person,
 * adding a genre to their details.
 *
 * @author Calvin nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class Author
    extends Person
{
    private static final int MAX_GENRE_LENGTH = 30;

    private final String genre;

    /**
     * Constructs an author with a name, date of birth,
     * date of death, and genre.
     *
     * @param name        the name
     * @param dateOfBirth the date of birth
     * @param dateOfDeath the date of death
     * @param genre       the genre
     */
    public Author(final Name name,
                  final Date dateOfBirth,
                  final Date dateOfDeath,
                  final String genre)
    {
        super(name, dateOfBirth, dateOfDeath);

        validateGenre(genre);

        this.genre = genre;
    }

    /**
     * Returns the genre.
     *
     * @return the genre
     */
    public String getGenre()
    {
        return genre;
    }

    /**
     * Validates that the genre input is valid.
     *
     * @param genre the genre to validate
     */
    private static void validateGenre(final String genre)
    {
        if (genre == null)
        {
            throw new IllegalArgumentException("Genre cannot be null");
        }

        if (genre.length() > MAX_GENRE_LENGTH)
        {
            throw new IllegalArgumentException("Genre length exceeds maximum length");
        }

        if (genre.isBlank())
        {
            throw new IllegalArgumentException("Genre cannot be blank");
        }
    }

    /**
     * Displays this author's information.
     */
    @Override
    public void display()
    {
        final StringBuilder builder;

        builder = new StringBuilder();

        builder.append("Name: ")
            .append(getName().getFirst())
            .append(" ")
            .append(getName().getLast())
            .append(", Date of Birth: ")
            .append(getDateOfBirth());

        if (getDateOfDeath() != null)
        {
            builder.append(", Date of Death: ")
                .append(getDateOfDeath());
        }

        builder.append(", Genre: ")
            .append(genre);

        System.out.println(builder);

    }
}
