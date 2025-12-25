package ca.bcit.comp2522.termproject;

import ca.bcit.comp2522.termproject.dadjokegame.DadJokeGame;
import ca.bcit.comp2522.termproject.wordgame.WordGame;
import ca.bcit.comp2522.termproject.numbergame.NumberGameLauncher;

import java.util.Scanner;

public final class Main
{
    private static final int NO_ARGS = 0;

    public static void main(final String[] args)
    {
        try(Scanner scan = new Scanner(System.in))
        {
            boolean stillRunning;
            String  input;

            stillRunning = true;

            while(stillRunning)
            {
                System.out.println(
                    "===== Term Project Main Menu =====\n" +
                        "Press W to play the Word game.\n" +
                        "Press N to play the Number game.\n" +
                        "Press M to play the Dad Joke game.\n" +
                        "Press Q to quit.");

                System.out.println("Select a game to play: ");
                input = scan.nextLine().trim();

                if(input.equalsIgnoreCase("q"))
                {
                    System.out.println("Goodbye!!!");
                    stillRunning = false;
                }
                else if(input.equalsIgnoreCase("w"))
                {
                    System.out.println("Word game has been selected");

                    final WordGame wordGame;
                    wordGame = new WordGame();

                    wordGame.play();
                }
                else if(input.equalsIgnoreCase("n"))
                {
                    System.out.println("Number game has been selected");
                    NumberGameLauncher.main(new String[NO_ARGS]);
                }
                else if(input.equalsIgnoreCase("m"))
                {
                    System.out.println("Dad joke game has been selected");

                    final DadJokeGame dadJokeGame;
                    dadJokeGame = new DadJokeGame();

                    dadJokeGame.start();
                }
                else
                {
                    System.out.println("Invalid input, try again.\n");
                }
            }
        }
    }
}
