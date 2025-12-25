package ca.bcit.comp2522.termproject.numbergame;

import javafx.application.Application;

import java.util.Random;

/**
 * Represents the shared structure and behaviour common to all games.
 *
 * @author Calvin
 * @version 1.0
 */
public abstract class Game extends Application
    implements Playable
{
    private static final int INCLUSIVE_ADJUSTMENT = 1;

    protected final Random random;

    /**
     * Constructs a Game with shared behaviours.
     */
    public Game()
    {
        random = new Random();
    }

    /**
     * Generates a random number between the given bounds,.
     *
     * @param min the minimum value
     * @param max the maximum value
     * @return a random integer
     */
    protected int generateRandomInRange(final int min, final int max)
    {
        final int range;
        range = (max - min) + INCLUSIVE_ADJUSTMENT;
        return random.nextInt(range) + min;
    }
}
