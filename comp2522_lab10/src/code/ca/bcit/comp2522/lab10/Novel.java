package ca.bcit.comp2522.lab10;

/**
 * Data object representing a novel.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class Novel
{
    private final String title;
    private final String authorName;
    private final int    yearPublished;

    /**
     * Constructs a Novel.
     *
     * @param title         the title
     * @param authorName    the author's name
     * @param yearPublished the published year
     */
    public Novel(final String title, final String authorName, final int yearPublished)
    {
        validateTitle(title);
        validateAuthorName(authorName);

        this.title = title;
        this.authorName = authorName;
        this.yearPublished = yearPublished;
    }

    /**
     * Validates the title.
     *
     * @param title the title
     */
    private static void validateTitle(final String title)
    {
        if (title == null || title.isBlank())
        {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
    }

    /**
     * Validates the author name.
     *
     * @param authorName the author name
     */
    private static void validateAuthorName(final String authorName)
    {
        if (authorName == null || authorName.isBlank())
        {
            throw new IllegalArgumentException("Author name cannot be null or blank");
        }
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
     * Returns the author name.
     *
     * @return the author name
     */
    public String getAuthorName()
    {
        return authorName;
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

    @Override
    public String toString()
    {
        return String.format("%s by %s, %d", title, authorName, yearPublished);
    }
}
