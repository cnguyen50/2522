package ca.bcit.comp2522.termproject.numbergame;

import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.geometry.Pos;

/**
 * Represents the Number Game UI and logic.
 *
 * @author Calvin
 * @version 1.0
 */
public final class NumberGame extends Game implements Playable
{
    private static final int    BUTTON_WIDTH       = 80;
    private static final int    BUTTON_HEIGHT      = 50;
    private static final int    GRID_HGAP          = 10;
    private static final int    GRID_VGAP          = 10;
    private static final int    START_INDEX        = 0;
    private static final int    GRID_ROWS          = 4;
    private static final int    GRID_COLS          = 5;
    private static final int    GRID_SIZE          = GRID_ROWS * GRID_COLS;
    private static final int    RANDOM_MIN         = 1;
    private static final int    RANDOM_MAX         = 1000;
    private static final int    EMPTY_SLOT         = -1;
    private static final int    INITIAL_PLACEMENTS = 0;
    private static final int    NEXT_INDEX_OFFSET  = 1;
    private static final int    ROOT_SPACING       = 10;
    private static final int    NO_GAMES_PLAYED    = 0;
    private static final double DEFAULT_AVG_SCORE  = 0.0;

    private final Button[] slots;
    private final int[]    values;
    private final Label    currentNumberLabel;

    private int currentNumber;
    private int numbersPlaced;
    private int totalGamesPlayed;
    private int totalWins;
    private int totalLosses;
    private int totalPlacements;

    /**
     * Constructs a NumberGame object.
     */
    public NumberGame()
    {
        slots = new Button[GRID_SIZE];
        values = new int[GRID_SIZE];

        for(int i = 0; i < GRID_SIZE; i++)
        {
            values[i] = EMPTY_SLOT;
        }

        currentNumber = generateRandomNumber();
        numbersPlaced = INITIAL_PLACEMENTS;

        currentNumberLabel = new Label("Place this number: " + currentNumber);
        currentNumberLabel.setAlignment(Pos.CENTER);
    }

    /**
     * Generates a random number between RANDOM_MIN and RANDOM_MAX.
     */
    private int generateRandomNumber()
    {
        return generateRandomInRange(RANDOM_MIN, RANDOM_MAX);
    }

    @Override
    public void start(final Stage stage)
    {
        stage.setTitle("Number Game");

        final GridPane grid;
        grid = new GridPane();

        grid.setHgap(GRID_HGAP);
        grid.setVgap(GRID_VGAP);

        int index = START_INDEX;

        for(int row = 0; row < GRID_ROWS; row++)
        {
            for(int col = 0; col < GRID_COLS; col++)
            {
                final Button button = new Button("-");
                button.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);

                slots[index] = button;

                final int slotIndex = index;
                button.setOnAction(e -> handleSlotClick(slotIndex));

                grid.add(button, col, row);
                index++;
            }
        }

        final VBox root;
        root = new VBox();

        root.setSpacing(ROOT_SPACING);
        root.setAlignment(Pos.CENTER);

        root.getChildren().add(currentNumberLabel);
        root.getChildren().add(grid);


        final Scene scene;
        scene = new Scene(root);

        stage.setScene(scene);
        stage.sizeToScene();
        stage.setResizable(false);
        stage.show();
    }

    /**
     * Handling clicking on board slots.
     *
     * @param index the index
     */
    private void handleSlotClick(final int index)
    {
        if(values[index] != EMPTY_SLOT)
        {
            return;
        }

        if(!isValidPlacement(index, currentNumber))
        {
            showLoseWindow();
            return;
        }

        values[index] = currentNumber;
        slots[index].setText(String.valueOf(currentNumber));
        numbersPlaced++;

        if(numbersPlaced == GRID_SIZE)
        {
            showWinWindow();
            return;
        }

        currentNumber = generateRandomNumber();

        if(!canPlaceNumber(currentNumber))
        {
            currentNumberLabel.setText("Impossible to place the next number: " + currentNumber);
            showLoseWindow();
            return;
        }

        currentNumberLabel.setText("Place this number: " + currentNumber);
    }

    /**
     * Checks if number can be placed anywhere valid.
     *
     * @param number the number
     * @return true if number can be placed
     */
    private boolean canPlaceNumber(final int number)
    {
        for(int i = 0; i < GRID_SIZE; i++)
        {
            if(values[i] == EMPTY_SLOT && isValidPlacement(i, number))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Determines whether the placement is valid.
     *
     * @param index  the index
     * @param number the number
     * @return true if placement of number is valid
     */
    private boolean isValidPlacement(final int index, final int number)
    {
        for(int i = 0; i < index; i++)
        {
            if(values[i] != EMPTY_SLOT && values[i] > number)
            {
                return false;
            }
        }

        for(int i = index + NEXT_INDEX_OFFSET; i < GRID_SIZE; i++)
        {
            if(values[i] != EMPTY_SLOT && values[i] < number)
            {
                return false;
            }
        }

        return true;
    }

    /**
     * Displays lose window and handles restarting or closing game.
     */
    private void showLoseWindow()
    {
        final Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText("You Lost!");
        alert.setContentText("Would you like to try again?");
        alert.setGraphic(null);

        final ButtonType tryAgain;
        final ButtonType quit;

        tryAgain = new ButtonType("Try Again");
        quit = new ButtonType("Quit");

        alert.getButtonTypes().setAll(tryAgain, quit);

        final ButtonType result;
        result = alert.showAndWait().orElse(quit);

        if(result == tryAgain)
        {
            totalGamesPlayed++;
            totalLosses++;
            totalPlacements += numbersPlaced;

            resetGame();
        }
        else
        {
            closeGame();
        }
    }

    /**
     * Displays a win window and offers options to restart or quit the game..
     */
    private void showWinWindow()
    {
        final Alert alert;
        alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("You Win!");
        alert.setHeaderText("Congratulations!");
        alert.setContentText("Play again?");
        alert.setGraphic(null);

        final ButtonType tryAgain;
        final ButtonType quit;

        tryAgain = new ButtonType("Try Again");
        quit = new ButtonType("Quit");

        alert.getButtonTypes().setAll(tryAgain, quit);

        final ButtonType result;
        result = alert.showAndWait().orElse(quit);

        if(result == tryAgain)
        {
            totalGamesPlayed++;
            totalWins++;
            totalPlacements += numbersPlaced;

            resetGame();
        }
        else
        {
            closeGame();
        }
    }

    /**
     * Resets the game board and generates new starting number.
     */
    @Override
    public void resetGame()
    {
        for(int i = 0; i < GRID_SIZE; i++)
        {
            values[i] = EMPTY_SLOT;
            slots[i].setText("-");
        }

        numbersPlaced = INITIAL_PLACEMENTS;
        currentNumber = generateRandomNumber();
        currentNumberLabel.setText("Place this number: " + currentNumber);
    }

    /**
     * Shows the final score summary and closes the game window.
     */
    @Override
    public void closeGame()
    {
        showFinalScoreSummary();

        final Stage stage;
        stage = (Stage) currentNumberLabel.getScene().getWindow();
        stage.close();
    }

    /**
     * Displays the total games, wins, loses and average score.
     */
    private void showFinalScoreSummary()
    {
        final double average;

        if(totalGamesPlayed == NO_GAMES_PLAYED)
        {
            average = DEFAULT_AVG_SCORE;
        }
        else
        {
            average = (double) totalPlacements / totalGamesPlayed;
        }

        final Alert alert;
        alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Final Score Summary");
        alert.setHeaderText("Your Number Game Results");
        alert.setGraphic(null);

        alert.setContentText(
            "Games played: " + totalGamesPlayed + "\n" +
                "Wins: " + totalWins + "\n" +
                "Losses: " + totalLosses + "\n" +
                "Successful placements: " + totalPlacements + "\n" +
                "Average placements per game: " + String.format("%.2f", average)
                            );

        alert.showAndWait();
    }
}
