package ca.bcit.comp2522.termproject.numbergame;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Launches the NumberGame JavaFX application.
 *
 * @author Calvin
 * @version 1.0
 */
public final class NumberGameLauncher extends Application
{
    /**
     * Starts JavaFX and creates the NumberGame UI.
     *
     * @param stage the primary stage
     */
    @Override
    public void start(final Stage stage)
    {
        final NumberGame game;
        game = new NumberGame();

        game.start(stage);
    }

    /**
     * Main entry point.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args)
    {
        launch(args);
    }
}
