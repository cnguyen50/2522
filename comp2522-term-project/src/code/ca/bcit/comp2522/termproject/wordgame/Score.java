package ca.bcit.comp2522.termproject.wordgame;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents a score entry for WordGame.
 *
 * @author Calvin Nguyen
 * @version 1.1
 */
public class Score
{
    private static final int    POINTS_FIRST_ATTEMPT     = 2;
    private static final int    POINTS_SECOND_ATTEMPT    = 1;
    private static final int    POINTS_INCORRECT_ATTEMPT = 0;
    private static final int    ZERO_GAMES               = 0;
    private static final double ZERO_AVERAGE             = 0.0;

    private static final DateTimeFormatter FORMATTER =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime dateTimePlayed;
    private final int           numGamesPlayed;
    private final int           numCorrectFirstAttempt;
    private final int           numCorrectSecondAttempt;
    private final int           numIncorrectTwoAttempts;

    /**
     * Constructs a Score entry.
     *
     * @param dateTimePlayed          the date/time this score was recorded
     * @param numGamesPlayed          total games played
     * @param numCorrectFirstAttempt  number correct on first attempt
     * @param numCorrectSecondAttempt number correct on second attempt
     * @param numIncorrectTwoAttempts number incorrect after two attempts
     */
    public Score(final LocalDateTime dateTimePlayed,
                 final int numGamesPlayed,
                 final int numCorrectFirstAttempt,
                 final int numCorrectSecondAttempt,
                 final int numIncorrectTwoAttempts)
    {
        this.dateTimePlayed = dateTimePlayed;
        this.numGamesPlayed = numGamesPlayed;
        this.numCorrectFirstAttempt = numCorrectFirstAttempt;
        this.numCorrectSecondAttempt = numCorrectSecondAttempt;
        this.numIncorrectTwoAttempts = numIncorrectTwoAttempts;
    }

    /**
     * Calculates the total score using first-, second-, and incorrect-attempt counts.
     *
     * @return total score (integer points)
     */
    public int getScore()
    {
        return (numCorrectFirstAttempt * POINTS_FIRST_ATTEMPT) +
            (numCorrectSecondAttempt * POINTS_SECOND_ATTEMPT) +
            (numIncorrectTwoAttempts * POINTS_INCORRECT_ATTEMPT);
    }

    /**
     * Calculates average score per game.
     *
     * @return the average points
     */
    public double calculateAverageScore()
    {
        final int totalPoints;

        totalPoints = (numCorrectFirstAttempt * POINTS_FIRST_ATTEMPT) +
            (numCorrectSecondAttempt * POINTS_SECOND_ATTEMPT) +
            (numIncorrectTwoAttempts * POINTS_INCORRECT_ATTEMPT);

        if(numGamesPlayed == ZERO_GAMES)
        {
            return ZERO_AVERAGE;
        }

        return (double) totalPoints / numGamesPlayed;
    }

    /**
     * Appends this score to a file.
     *
     * @param fileName the file name
     * @throws IOException if writing fails
     */
    public void appendToFile(final String fileName) throws IOException
    {
        try(FileWriter writer = new FileWriter(fileName, true))
        {
            writer.write(dateTimePlayed.format(FORMATTER) + System.lineSeparator());
            writer.write(numGamesPlayed + System.lineSeparator());
            writer.write(numCorrectFirstAttempt + System.lineSeparator());
            writer.write(numCorrectSecondAttempt + System.lineSeparator());
            writer.write(numIncorrectTwoAttempts + System.lineSeparator());
        }
    }

    /**
     * Appends a score to a file (static version required by ScoreTest).
     *
     * @param score    the Score object to append
     * @param fileName name of file to append to
     * @throws IOException if file writing fails
     */
    public static void appendScoreToFile(final Score score,
                                         final String fileName)
        throws IOException
    {
        try(FileWriter writer = new FileWriter(fileName, true))
        {
            writer.write(score.dateTimePlayed.format(FORMATTER) + System.lineSeparator());
            writer.write(score.numGamesPlayed + System.lineSeparator());
            writer.write(score.numCorrectFirstAttempt + System.lineSeparator());
            writer.write(score.numCorrectSecondAttempt + System.lineSeparator());
            writer.write(score.numIncorrectTwoAttempts + System.lineSeparator());
        }
    }

    /**
     * Read all scores stored in a given file.
     *
     * @param fileName the file name
     * @return a list of scores
     * @throws IOException if file can't be read
     */
    public static List<Score> readScoresFromFile(final String fileName) throws IOException
    {
        final File        file;
        final List<Score> scores;

        file = new File(fileName);
        scores = new ArrayList<Score>();

        if(!file.exists())
        {
            return scores;
        }

        try(Scanner scanner = new Scanner(file))
        {
            while(scanner.hasNext())
            {
                final String dateString;

                dateString = scanner.nextLine().trim();

                if(dateString.isEmpty())
                {
                    continue;
                }

                final LocalDateTime dateTime;
                final int           games;
                final int           first;
                final int           second;
                final int           incorrect;

                dateTime = LocalDateTime.parse(dateString, FORMATTER);
                games = Integer.parseInt(scanner.nextLine().trim());
                first = Integer.parseInt(scanner.nextLine().trim());
                second = Integer.parseInt(scanner.nextLine().trim());
                incorrect = Integer.parseInt(scanner.nextLine().trim());

                final Score score;
                score = new Score(dateTime, games, first, second, incorrect);

                scores.add(score);
            }
        }
        return scores;
    }

    /**
     * Returns the score with the highest average score.
     *
     * @param scores list of scores
     * @return the highest score
     */
    public static Score findHighScore(final List<Score> scores)
    {
        Score best;
        best = null;

        for(final Score score : scores)
        {
            if(best == null
                || score.calculateAverageScore() > best.calculateAverageScore())
            {
                best = score;
            }
        }

        return best;
    }

    /**
     * Returns a formatted string representation of the score entry.
     *
     * @return a human-readable formatted score entry
     */
    @Override
    public String toString()
    {
        final int           totalScore;
        final StringBuilder builder;

        totalScore = getScore();
        builder = new StringBuilder();

        builder.append("Date and Time: ")
            .append(dateTimePlayed.format(FORMATTER))
            .append(System.lineSeparator());

        builder.append("Games Played: ")
            .append(numGamesPlayed)
            .append(System.lineSeparator());

        builder.append("Correct First Attempts: ")
            .append(numCorrectFirstAttempt)
            .append(System.lineSeparator());

        builder.append("Correct Second Attempts: ")
            .append(numCorrectSecondAttempt)
            .append(System.lineSeparator());

        builder.append("Incorrect Attempts: ")
            .append(numIncorrectTwoAttempts)
            .append(System.lineSeparator());

        builder.append("Score: ")
            .append(totalScore)
            .append(" points")
            .append(System.lineSeparator());

        return builder.toString();
    }

    /**
     * Gets the date and time when score is recorded.
     *
     * @return the LocalDateTime representing when this score was created
     */
    public LocalDateTime getDateTimePlayed()
    {
        return dateTimePlayed;
    }

    /**
     * Gets the number of games played.
     *
     * @return total number of games
     */
    public int getNumGamesPlayed()
    {
        return numGamesPlayed;
    }

    /**
     * Gets the number of questions answered correctly on first attempt.
     *
     * @return the count of first attempt correct answers
     */
    public int getNumCorrectFirstAttempt()
    {
        return numCorrectFirstAttempt;
    }

    /**
     * Gets the number of questions answered correctly on second attempt.
     *
     * @return the count of second attempt correct answers
     */
    public int getNumCorrectSecondAttempt()
    {
        return numCorrectSecondAttempt;
    }

    /**
     * Gets the number of questions answered incorrectly after two attempts.
     *
     * @return the count of incorrect answers
     */
    public int getNumIncorrectTwoAttempts()
    {
        return numIncorrectTwoAttempts;
    }
}
