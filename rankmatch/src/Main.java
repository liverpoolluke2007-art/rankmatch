import java.util.Scanner;

/**
 * Starts the program: creates the objects the game needs, then plays one game.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHelper input = new InputHelper(scanner);
        ConsoleUI ui = new ConsoleUI();
        HighScoreTable highScores = new HighScoreTable("highscores.txt");

        Game game = new Game(input, ui, highScores);
        try {
            game.play();
        } catch (IllegalStateException e) {
            System.out.println();
            System.out.println("Input ended, so the game has stopped.");
        }
        scanner.close();
    }
}