package ca.bcit.comp2522.termproject.dadjokegame;

/**
 * Thrown when the user's guess is invalid.
 *
 * @author Calvin
 * @version 1.0
 */
public final class InvalidGuessException extends Exception
{
    /**
     * Constructs an InvalidGuessException with a message.
     *
     * @param message the error message
     */
    public InvalidGuessException(final String message)
    {
        super(message);
    }
}
