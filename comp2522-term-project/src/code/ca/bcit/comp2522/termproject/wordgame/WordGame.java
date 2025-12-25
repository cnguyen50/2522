package ca.bcit.comp2522.termproject.wordgame;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.Scanner;
import java.util.List;
import java.text.Normalizer;

/**
 * Runs the WordGame game.
 *
 * @author Calvin
 * @version 1.0
 */
public final class WordGame
{
    private static final int TOTAL_ROUNDS                = 10;
    private static final int QUESTION_TYPE_COUNT         = 3;
    private static final int ZERO_COUNT                  = 0;
    private static final int QUESTION_COUNTRY_TO_CAPITAL = 0;
    private static final int QUESTION_FACT               = 1;

    private final World   world;
    private final Scanner scanner;
    private final Random  random;

    private int numGamesPlayed;
    private int numCorrectFirstAttempt;
    private int numCorrectSecondAttempt;
    private int numIncorrectTwoAttempts;

    /**
     * Constructs a WordGame.
     */
    public WordGame()
    {
        world = new World();
        scanner = new Scanner(System.in);
        random = new Random();

        resetSessionStats();
    }

    /**
     * Starts the WordGame.
     */
    public void play()
    {
        boolean playAgain;
        playAgain = true;

        while(playAgain)
        {
            resetSessionStats();
            runGameRounds();
            saveAndDisplayResults();
            playAgain = askPlayAgain();
        }

        System.out.println("Goodbye!");
    }

    /**
     * Resets counters for a new session.
     */
    private void resetSessionStats()
    {
        numGamesPlayed = ZERO_COUNT;
        numCorrectFirstAttempt = ZERO_COUNT;
        numCorrectSecondAttempt = ZERO_COUNT;
        numIncorrectTwoAttempts = ZERO_COUNT;
    }

    /**
     * Runs all quiz rounds.
     */
    private void runGameRounds()
    {
        for(int i = 0; i < TOTAL_ROUNDS; i++)
        {
            askRandomQuestion();
            numGamesPlayed++;
        }
    }

    /**
     * Produces a question of a randomly selected type.
     */
    private void askRandomQuestion()
    {
        final int type;
        type = random.nextInt(QUESTION_TYPE_COUNT);

        if(type == QUESTION_COUNTRY_TO_CAPITAL)
        {
            askCountryToCapitalQuestion();
        }
        else if(type == QUESTION_FACT)
        {
            askFactQuestion();
        }
        else
        {
            askCapitalToCountryQuestion();
        }
    }

    /**
     * Prompts the user with a capital city question.
     */
    private void askCountryToCapitalQuestion()
    {
        final Country country;
        country = world.getRandomCountry();

        final String correctAnswer;
        correctAnswer = country.getCapitalCityName();

        System.out.println("What is the capital of " + country.getName() + "?");

        evaluateAnswer(correctAnswer);
    }

    /**
     * Prompts the user with a fact-based question.
     */
    private void askFactQuestion()
    {
        final Country country;
        country = world.getRandomCountry();

        final String[] facts;
        facts = country.getFacts();

        final int index;
        index = random.nextInt(facts.length);

        final String fact;
        fact = facts[index];

        final String correctAnswer;
        correctAnswer = country.getName();

        System.out.println("Which country has this fact?");
        System.out.println("Fact: " + fact);

        evaluateAnswer(correctAnswer);
    }

    /**
     * Prompts the user with a country question from the capital.
     */
    private void askCapitalToCountryQuestion()
    {
        final Country country;
        final String  capital;
        final String  correctAnswer;

        country = world.getRandomCountry();
        capital = country.getCapitalCityName();
        correctAnswer = country.getName();

        System.out.println(capital + " is the capital of which country?");

        evaluateAnswer(correctAnswer);
    }

    /**
     * Handles user attempts and updates counters.
     */
    private void evaluateAnswer(final String correctAnswer)
    {
        System.out.print("Your answer: ");

        String attempt;
        attempt = scanner.nextLine().trim();

        if(normalize(attempt).equals(normalize(correctAnswer)))
        {
            numCorrectFirstAttempt++;
            System.out.println("Correct!\n");
            return;
        }

        System.out.println("Try again!");
        System.out.print("Your answer: ");

        attempt = scanner.nextLine().trim();

        if(normalize(attempt).equals(normalize(correctAnswer)))
        {
            numCorrectSecondAttempt++;
            System.out.println("Correct (second attempt)!\n");
        }
        else
        {
            numIncorrectTwoAttempts++;
            System.out.println("Incorrect. The correct answer was: " +
                correctAnswer + "\n");
        }
    }

    /**
     * Saves and displays high score results.
     */
    private void saveAndDisplayResults()
    {
        final LocalDateTime now;
        now = LocalDateTime.now();

        final Score score;
        score = new Score(now,
            numGamesPlayed,
            numCorrectFirstAttempt,
            numCorrectSecondAttempt,
            numIncorrectTwoAttempts);

        try
        {
            score.appendToFile("score.txt");

            final List<Score> scores;
            final Score       best;
            final double      avg;

            scores = Score.readScoresFromFile("score.txt");
            best = Score.findHighScore(scores);
            avg = score.calculateAverageScore();

            System.out.println("Your average score: " + avg);

            if(best == score)
            {
                System.out.println("NEW HIGH SCORE!");
            }
            else if(best != null)
            {
                System.out.println("High score to beat: "
                    + best.calculateAverageScore()
                    + " from " + best.getDateTimePlayed());
            }
        }
        catch(final IOException e)
        {
            System.out.println("Could not save or load scores.");
        }
    }

    /**
     * Asks user if they want to play again.
     *
     * @return true if yes or y is entered
     */
    private boolean askPlayAgain()
    {
        System.out.print("Play again? (yes/no): ");

        final String response;
        response = scanner.nextLine().trim();

        if(response.equalsIgnoreCase("yes") ||
            response.equalsIgnoreCase("y"))
        {
            return true;
        }

        return false;
    }

    /**
     * Normalizes a string by removing accents and converts to lowercase.
     *
     * @param input the input
     * @return a normalized string
     */
    private String normalize(final String input)
    {
        if(input == null)
        {
            return "";
        }

        final String normalized;
        normalized = Normalizer.normalize(input, Normalizer.Form.NFD);

        return normalized.replaceAll("\\p{M}", "").toLowerCase();
    }

}
