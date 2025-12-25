package ca.bcit.comp2522.lab9;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Handles reading and writing the high score.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public final class HighScoreService
{
    private static final int NO_BEST_SCORE    = -1;
    private static final int INDEX_FIRST_LINE = 0;
    private static final int SPLIT_PARTS      = 2;
    private static final int INDEX_VALUE_PART = 1;

    private final Path highScorePath;

    /**
     * Constructs a HighScoreService and initializes the file path.
     */
    public HighScoreService()
    {
        highScorePath = Paths.get("data", "highscore.txt");
    }

    /**
     * Reads the saved high score.
     *
     * @return the high score
     */
    public int readBest()
    {
        if(Files.notExists(highScorePath))
        {
            return NO_BEST_SCORE;
        }

        try
        {
            final List<String> lines;
            final String       line;
            final String[]     parts;
            final String       numberPart;

            lines = Files.readAllLines(highScorePath);

            if(lines.isEmpty())
            {
                return NO_BEST_SCORE;
            }

            line = lines.get(INDEX_FIRST_LINE);
            parts = line.split("=");

            if(parts.length != SPLIT_PARTS)
            {
                return NO_BEST_SCORE;
            }

            numberPart = parts[INDEX_VALUE_PART].trim();

            try
            {
                return Integer.parseInt(numberPart);
            }
            catch(final NumberFormatException e)
            {
                return NO_BEST_SCORE;
            }
        }
        catch(final IOException e)
        {
            e.printStackTrace();
            return NO_BEST_SCORE;
        }
    }

    /**
     * Writes a new high score.
     *
     * @param newScore the high score to save
     */
    public void writeBest(final int newScore)
    {
        try
        {
            final String text;
            text = "COUNTRY=" + newScore;

            Files.writeString(highScorePath, text);
        }
        catch(final IOException e)
        {
            e.printStackTrace();
        }
    }
}
