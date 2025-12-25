package ca.bcit.comp2522.termproject.numbergame;

/**
 * Represents common game actions that all games must support.
 *
 * @author Calvin
 * @version 1.0
 */
public interface Playable
{
    /**
     * Resets the game to its initial state.
     */
    void resetGame();

    /**
     * Closes the game window.
     */
    void closeGame();
}
