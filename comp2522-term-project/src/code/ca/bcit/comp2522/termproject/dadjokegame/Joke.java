package ca.bcit.comp2522.termproject.dadjokegame;

import java.util.Objects;

/**
 * Represents a general joke with a setup and punchline.
 *
 * @author Calvin Nguyen
 * @version 1.0
 */
public abstract class Joke
{
    private final String setUp;
    private final String punchLine;

    /**
     * Constructs a Joke.
     *
     * @param setUp     the joke setup
     * @param punchLine the joke punchline
     */
    public Joke(final String setUp, final String punchLine)
    {
        validateSetUp(setUp);
        validatePunchLine(punchLine);

        this.setUp = setUp;
        this.punchLine = punchLine;
    }

    /**
     * Returns the setup.
     *
     * @return the setup
     */
    public String getSetUp()
    {
        return setUp;
    }

    /**
     * Returns the punchline.
     *
     * @return the punchline
     */
    public String getPunchLine()
    {
        return punchLine;
    }

    /**
     * Checks if guess matches punchline.
     *
     * @param guess the guess
     * @return true if guess is correct
     */
    public abstract boolean checkGuess(final String guess);

    /**
     * Validates the setup.
     *
     * @param setUp the setup
     */
    private void validateSetUp(final String setUp)
    {
        if(setUp == null || setUp.isBlank())
        {
            throw new IllegalArgumentException("Setup cannot be null or blank");
        }
    }

    /**
     * Validates the punchline.
     *
     * @param punchLine the punchline
     */
    private void validatePunchLine(final String punchLine)
    {
        if(punchLine == null || punchLine.isBlank())
        {
            throw new IllegalArgumentException("Punchline cannot be null or blank");
        }
    }

    @Override
    public boolean equals(final Object other)
    {
        if(this == other)
        {
            return true;
        }

        if(!(other instanceof Joke))
        {
            return false;
        }

        final Joke that;
        that = (Joke) other;

        return Objects.equals(setUp, that.setUp)
            && Objects.equals(punchLine, that.punchLine);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(setUp, punchLine);
    }
}
