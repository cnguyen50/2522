package ca.bcit.comp2522.termproject.dadjokegame;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

/**
 * Represents a dad joke guessing game.
 *
 * @author Calvin
 * @version 1.0
 */
public class DadJokeGame implements Playable
{
    private static final int    RANK_DAD_THRESHOLD        = 90;
    private static final int    RANK_PUN_MASTER_THRESHOLD = 75;
    private static final int    RANK_ALMOST_DAD_THRESHOLD = 50;
    private static final int    RANK_TRYING_THRESHOLD     = 25;
    private static final int    MAX_PARTS_LENGTH          = 2;
    private static final int    SET_UP_INDEX              = 0;
    private static final int    PUNCH_LINE_INDEX          = 1;
    private static final String JOKE_FILE_PATH            = "src/code/ca/bcit/comp2522/termproject/dadjokegame/jokes" +
        ".txt";

    private static final String[] STOPWORDS = {
        "the", "a", "an", "it", "was", "is", "to", "and"
    };

    private final List<Joke>   jokes;
    private final Scanner      scanner;
    private final ScoreTracker scoreTracker;
    private final Random       random;

    /**
     * Constructs a DadJokeGame.
     */
    public DadJokeGame()
    {
        jokes = loadJokes();
        scanner = new Scanner(System.in);
        scoreTracker = new ScoreTracker();
        random = new Random();
    }

    /**
     * Starts the Dad Joke Game loop.
     */
    @Override
    public void start()
    {
        System.out.println("\n======Dad Joke Game======");
        System.out.println("Rules:");
        System.out.println("- Guess the punchline!");
        System.out.println("- If the joke is too painful, type 'skip'.");
        System.out.println("- If you can't handle the heat, type 'quit'.\n");

        final List<Joke> pool;
        pool = new ArrayList<>(jokes);

        while(!pool.isEmpty())
        {
            final Joke joke;
            joke = getRandomJoke(pool);

            System.out.println("Joke: " + joke.getSetUp());
            boolean answered;
            answered = false;

            while(!answered)
            {
                try
                {
                    final String guess;
                    guess = readGuess();

                    if("quit".equalsIgnoreCase(guess))
                    {
                        showFinalScore();
                        return;
                    }

                    if("skip".equalsIgnoreCase(guess))
                    {
                        System.out.println("Skipped! The punchline was: " +
                            joke.getPunchLine());

                        scoreTracker.recordAttempt();
                        answered = true;
                    }
                    else if(joke.checkGuess(guess))
                    {
                        System.out.println("You got it!\n");
                        scoreTracker.recordWin();
                        answered = true;
                    }
                    else if(isCloseGuess(guess, joke.getPunchLine()))
                    {
                        System.out.println("Close! You're on the right track!");
                        scoreTracker.recordAttempt();
                    }
                    else
                    {
                        System.out.println("Wrong! The punchline was: " +
                            joke.getPunchLine() + "\n");

                        scoreTracker.recordAttempt();
                        answered = true;
                    }
                }
                catch(final InvalidGuessException e)
                {
                    System.out.println("Invalid guess: " + e.getMessage());
                }
            }

            pool.remove(joke);
        }

        showFinalScore();
    }

    /**
     * Reads the user's guess from input.
     *
     * @return trimmed guess from the user
     * @throws InvalidGuessException if guess is blank or null
     */
    private String readGuess() throws InvalidGuessException
    {
        final String guess;
        guess = scanner.nextLine();

        if(guess == null || guess.isBlank())
        {
            throw new InvalidGuessException("Guess can't be null or blank");
        }

        return guess.trim();
    }

    /**
     * Loads jokes from file.
     *
     * @return list of Joke objects loaded from file
     */
    private List<Joke> loadJokes()
    {
        final List<Joke> jokes;
        final File       file;

        jokes = new ArrayList<>();
        file = new File(JOKE_FILE_PATH);

        try(Scanner fileScanner = new Scanner(file))
        {
            while(fileScanner.hasNextLine())
            {
                final String   line;
                final String[] parts;

                line = fileScanner.nextLine().strip();
                parts = line.split(";");

                if(line.isBlank())
                {
                    continue;
                }

                if(parts.length != MAX_PARTS_LENGTH)
                {
                    continue;
                }

                jokes.add(new SimpleJoke(
                    parts[SET_UP_INDEX].trim(),
                    parts[PUNCH_LINE_INDEX].trim()
                ));
            }
        }
        catch(final FileNotFoundException e)
        {
            System.out.println("Can't find jokes file");
        }

        return jokes;
    }

    /**
     * Checks if a word matches a stopword.
     *
     * @param word word to check
     * @return true it's a stopword
     */
    private boolean isStopword(final String word)
    {
        for(final String stop : STOPWORDS)
        {
            if(stop.equals(word))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a random joke from a pool of remaining jokes.
     *
     * @param pool the list of available jokes
     * @return a random Joke
     */
    private Joke getRandomJoke(final List<Joke> pool)
    {
        final int index;
        index = random.nextInt(pool.size());
        return pool.get(index);
    }

    /**
     * Determines whether the guess is close to the punchline.
     *
     * @param guess     guess
     * @param punchline actual punchline
     * @return true if guess contains a keyword of the punchline
     */
    private boolean isCloseGuess(final String guess, final String punchline)
    {
        final String   formattedGuess;
        final String[] words;

        formattedGuess = guess.toLowerCase().trim();
        words = punchline.toLowerCase().split(" ");

        return Arrays.stream(words)
            .map(String::trim)
            .filter(word -> !isStopword(word))
            .anyMatch(formattedGuess::contains);
    }

    /**
     * Displays final scoring results and dad rank.
     */
    private void showFinalScore()
    {
        System.out.println("\n====== Final Score ======");

        final int    correct;
        final int    incorrect;
        final double rawAccuracy;
        final int    accuracy;

        correct = scoreTracker.getCorrect();
        incorrect = scoreTracker.getIncorrect();
        rawAccuracy = scoreTracker.getAccuracy();
        accuracy = (int) Math.round(rawAccuracy);

        System.out.println("Correct answers: " + correct);
        System.out.println("Incorrect answers: " + incorrect);
        System.out.println("Accuracy: " + accuracy + "%");

        System.out.println(getDadRank(accuracy));

        System.out.println("=========================\n");
    }

    /**
     * Returns the player's dad-rank title based on accuracy.
     *
     * @param accuracy percent correct
     * @return dad joke rank message
     */
    private String getDadRank(final int accuracy)
    {
        if(accuracy >= RANK_DAD_THRESHOLD)
        {
            return "🎉CONGRATS! YOU ARE A DAD🎉";
        }
        else if(accuracy >= RANK_PUN_MASTER_THRESHOLD)
        {
            return "👍Pun Master👍";
        }
        else if(accuracy >= RANK_ALMOST_DAD_THRESHOLD)
        {
            return "Almost a Dad 🙂";
        }
        else if(accuracy >= RANK_TRYING_THRESHOLD)
        {
            return "Trying Your Best 😅";
        }
        else
        {
            return "You got a long way to go 😬";
        }
    }

    /**
     * Tracks game scoring.
     */
    private static final class ScoreTracker
    {
        private static final int    NO_ATTEMPTS      = 0;
        private static final double FULL_PERCENT     = 100.0;
        private static final double DEFAULT_ACCURACY = 0.0;

        private int correct;
        private int incorrect;

        /**
         * Records a correct guess.
         */
        void recordWin()
        {
            correct++;
        }

        /**
         * Records an incorrect guess.
         */
        void recordAttempt()
        {
            incorrect++;
        }

        /**
         * Returns correct guess count.
         *
         * @return correct count
         */
        int getCorrect()
        {
            return correct;
        }

        /**
         * Returns incorrect guess count.
         *
         * @return incorrect count
         */
        int getIncorrect()
        {
            return incorrect;
        }

        /**
         * Returns accuracy percentage.
         *
         * @return accuracy
         */
        double getAccuracy()
        {
            if(correct + incorrect == NO_ATTEMPTS)
            {
                return DEFAULT_ACCURACY;
            }

            return (correct * FULL_PERCENT) / (correct + incorrect);
        }
    }

}
