package ca.bcit.comp2522.bookstore;

/**
 * Represents a book written by an author, including
 * its title, publication year, and author information.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class Book
    implements Comparable<Book>,
    Printable,
    Reversible
{
    private static final int MAX_TITLE_LENGTH = 100;
    private static final int MIN_YEAR         = 1;
    private static final int CURRENT_YEAR     = 2025;

    // Constants for comparison logic
    private static final int OLDER_IS_LARGER  = 1;
    private static final int NEWER_IS_SMALLER = -1;
    private static final int SAME_YEAR        = 0;

    private final String title;
    private final int    yearPublished;
    private final Author author;

    /**
     * Constructs a book with a title, publication year,
     * and an author.
     *
     * @param title         the title
     * @param yearPublished the publication year
     * @param author        the author
     */
    public Book(final String title,
                final int yearPublished,
                final Author author)
    {
        validateTitle(title);
        validateYear(yearPublished);

        this.title         = title;
        this.yearPublished = yearPublished;
        this.author        = author;
    }

    /**
     * Returns the title.
     *
     * @return the title
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * Returns the publication year.
     *
     * @return the publication year
     */
    public int getYearPublished()
    {
        return yearPublished;
    }

    /**
     * Returns the author.
     *
     * @return the author
     */
    public Author getAuthor()
    {
        return author;
    }

    /**
     * Validates the title.
     *
     * @param title the title
     */
    private static void validateTitle(final String title)
    {
        if (title == null)
        {
            throw new IllegalArgumentException("Title cannot be null");
        }

        if (title.isBlank())
        {
            throw new IllegalArgumentException("Title cannot be blank");
        }

        if (title.length() > MAX_TITLE_LENGTH)
        {
            throw new IllegalArgumentException("Title exceeds maximum length");
        }
    }

    /**
     * Validates the year.
     *
     * @param year the year
     */
    private static void validateYear(final int year)
    {
        if (year < MIN_YEAR || year > CURRENT_YEAR)
        {
            throw new IllegalArgumentException("Year out of valid range");
        }
    }

    /**
     * Displays book information.
     */
    @Override
    public void display()
    {
        final StringBuilder builder;

        builder = new StringBuilder();

        builder.append("Title: ")
            .append(title)
            .append(", Year Published: ")
            .append(yearPublished)
            .append(", Author: ")
            .append(author.getName().getFirst())
            .append(" ")
            .append(author.getName().getLast());

        System.out.println(builder);
    }

    /**
     * Prints the book title in reverse.
     */
    @Override
    public void backward()
    {
        final StringBuilder builder;

        builder = new StringBuilder(title);

        System.out.println("Reversed title: " + builder.reverse());
    }

    /**
     * Compares two books based on publication year.
     *
     * @param that the other book to compare
     * @return a comparison result indicating order
     */
    @Override
    public int compareTo(final Book that)
    {
        if (this.yearPublished < that.yearPublished)
        {
            return OLDER_IS_LARGER;
        }
        else if (this.yearPublished > that.yearPublished)
        {
            return NEWER_IS_SMALLER;
        }
        else
        {
            return SAME_YEAR;
        }
    }
}
