package ca.bcit.comp2522.bookstore;

/**
 * Represents an autobiography extends the Biography class.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class Autobiography
    extends Biography
{
    /**
     * Constructs an Autobiography where the author and subject
     * are the same person.
     *
     * @param title         the title
     * @param yearPublished the publication year
     * @param author        the author and subject
     */
    public Autobiography(final String title,
                         final int yearPublished,
                         final Author author)
    {
        super(title, yearPublished, author, author);
    }

    /**
     * Displays this autobiography's information.
     */
    @Override
    public void display()
    {
        final StringBuilder builder;

        builder = new StringBuilder();

        builder.append("Title: ")
            .append(getTitle())
            .append(", Year Published: ")
            .append(getYearPublished())
            .append(", Author/Subject: ")
            .append(getAuthor().getName().getFirst())
            .append(" ")
            .append(getAuthor().getName().getLast())
            .append(" (Autobiography)");

        System.out.println(builder);
    }
}
