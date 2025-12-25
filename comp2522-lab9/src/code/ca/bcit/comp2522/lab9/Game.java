package ca.bcit.comp2522.lab9;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Runs the Lucky Vault Country Guessing Game.
 *
 * @author Calvin
 * @author Taylor
 * @version 1.0
 */
public class Game
{
    private static final int NO_BEST_SCORE = -1;
    private static final int ZERO_ATTEMPTS = 0;
    private static final int ZERO_MATCHES  = 0;

    /**
     * Starts the Lucky Vault game.
     *
     * @param args unused
     */
    public static void main(final String[] args)
    {
        final WordList         wordList;
        final List<String>     countries;
        final HighScoreService highScoreService;
        final LoggerService    logger;
        final Scanner          scanner;
        final Random           random;
        final String           targetWord;
        final int              randomIndex;

        int attempts;
        int bestScore;
        int matchCount;

        wordList = new WordList();
        countries = wordList.loadCountries();
        highScoreService = new HighScoreService();
        bestScore = highScoreService.readBest();
        scanner = new Scanner(System.in);
        random = new Random();

        if(countries.isEmpty())
        {
            System.out.println("countries file is empty");
            return;
        }

        randomIndex = random.nextInt(countries.size());
        targetWord = countries.get(randomIndex);

        if(bestScore == NO_BEST_SCORE)
        {
            System.out.println("Current best: —");
        }
        else
        {
            System.out.println("Current best: " + bestScore);
        }

        System.out.println("LUCKY VAULT — COUNTRY MODE. Type QUIT to exit.");
        System.out.println("Secret word length: " + targetWord.length());

        try
        {
            logger = new LoggerService();
        }
        catch(final IOException e)
        {
            e.printStackTrace();
            return;
        }

        attempts = ZERO_ATTEMPTS;

        while(true)
        {
            System.out.print("Your guess: ");
            final String guessInput;
            guessInput = scanner.nextLine().trim().toLowerCase();

            if(guessInput.isEmpty())
            {
                System.out.println("Empty guess. Try again.");
                logger.log("", "empty");
                continue;
            }

            if(guessInput.equals("quit"))
            {
                System.out.println("Bye!");
                logger.log("QUIT", "exit");
                break;
            }

            attempts++;

            if(guessInput.length() != targetWord.length())
            {
                System.out.println("Wrong length.");
                logger.log(guessInput, "wrong_length");
                continue;
            }

            matchCount = ZERO_MATCHES;

            for(int i = 0; i < guessInput.length(); i++)
            {
                if(guessInput.charAt(i) == targetWord.charAt(i))
                {
                    matchCount++;
                }
            }

            if(guessInput.equals(targetWord))
            {
                System.out.println("Correct in " + attempts + " attempt(s)! Word was: " + targetWord);
                logger.log(guessInput, "correct in " + attempts);
                break;
            }

            System.out.println("Not it. " + matchCount + " letter(s) correct (right position).");
            logger.log(guessInput, "matches=" + matchCount);
        }

        if(attempts > ZERO_ATTEMPTS)
        {
            if(bestScore == NO_BEST_SCORE || attempts < bestScore)
            {
                highScoreService.writeBest(attempts);
            }
        }

        try
        {
            logger.close();
        }
        catch(final Exception e)
        {
            e.printStackTrace();
        }
    }
}
