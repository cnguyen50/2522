package ca.bcit.comp2522.termproject.dadjokegame;

/**
 * Represents a simple joke that checks exact punchline matches.
 *
 * @author Calvin Nguyen
 * @version 1.0
 */
public final class SimpleJoke extends Joke
{
    /**
     * Constructs a SimpleJoke.
     *
     * @param setUp     the setup
     * @param punchLine the punchline
     */
    public SimpleJoke(final String setUp, final String punchLine)
    {
        super(setUp, punchLine);
    }

    /**
     * Checks if guess matches the joke's punchline.
     *
     * @param guess the guess
     * @return true if guess matches punchline
     */
    @Override
    public boolean checkGuess(final String guess)
    {
        if(guess == null)
        {
            return false;
        }

        final String formattedGuess;
        final String formattedPunchLine;

        formattedGuess = guess.trim().toLowerCase();
        formattedPunchLine = getPunchLine().trim().toLowerCase();

        return formattedGuess.equals(formattedPunchLine);
    }
}
