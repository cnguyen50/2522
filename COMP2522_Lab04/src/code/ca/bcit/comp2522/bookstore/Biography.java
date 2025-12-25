package ca.bcit.comp2522.bookstore;

/**
 * Represents a biography book which extends the Book class.
 *
 * @author Calvin nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class Biography
    extends Book
{
    private final Person subject;

    /**
     * Constructs a Biography.
     *
     * @param title         the title
     * @param yearPublished the published year
     * @param author        the author
     * @param subject       the subject
     */
    public Biography(final String title,
                     final int yearPublished,
                     final Author author,
                     final Person subject)
    {
        super(title, yearPublished, author);

        validateSubject(subject);

        this.subject = subject;

    }

    /**
     * Validates the subject.
     *
     * @param subject the subject
     */
    private static void validateSubject(final Person subject)
    {
        if (subject == null)
        {
            throw new IllegalArgumentException("Subject cannot be null");
        }
    }


    /**
     * Returns the subject.
     *
     * @return the subject
     */
    public Person getSubject()
    {
        return subject;
    }

    /**
     * Displays this biography's information.
     */
    @Override
    public void display()
    {
        final StringBuilder builder;
        builder = new StringBuilder();

        builder.append("Biography: ")
            .append(getTitle())
            .append(", Year Published: ")
            .append(getYearPublished())
            .append(", Author: ")
            .append(getAuthor().getName().getFirst())
            .append(" ")
            .append(getAuthor().getName().getLast())
            .append(", Subject: ")
            .append(getSubject().getName().getFirst())
            .append(" ")
            .append(getSubject().getName().getLast());

        System.out.println(builder);
    }

    /**
     * Determines if two biographies are equal.
     *
     * @param obj the object to compare.
     * @return true if objects have the same subject
     */
    @Override
    public boolean equals(final Object obj)
    {
        if (this == obj)
        {
            return true;
        }

        if (!(obj instanceof Biography that))
        {
            return false;
        }

        return this.subject.equals(that.subject);
    }

}
