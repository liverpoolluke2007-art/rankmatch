import java.io.PrintStream;
import java.util.Scanner;

/**
 * Reads and validates all keyboard input. Every method keeps asking until it gets
 * a valid value, so bad input (letters for numbers, out-of-range values, blank names)
 * never crashes the game.
 *
 * The Scanner and output stream are passed in, so the whole program shares one Scanner
 * and the tests can supply fake input from a String.
 */
public class InputHelper {

    /** Longest name accepted, to keep the tables readable. */
    public static final int MAX_NAME_LENGTH = 20;

    private final Scanner scanner;
    private final PrintStream out;

    public InputHelper(Scanner scanner) {
        this(scanner, System.out);
    }

    public InputHelper(Scanner scanner, PrintStream out) {
        this.scanner = scanner;
        this.out = out;
    }

    /**
     * Reads a whole number between min and max inclusive,
     * e.g. readIntInRange("How many players? (1-4): ", 1, 4).
     */
    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line.trim());
                if (value >= min && value <= max) {
                    return value;
                }
                out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                out.println("That is not a whole number. Please try again.");
            }
        }
    }

    /**
     * Reads a player name: not blank, at most MAX_NAME_LENGTH characters, and no commas
     * (commas are kept out of names so they can be used as a separator when saving).
     */
    public String readName(String prompt) {
        while (true) {
            String name = readLine(prompt).trim();
            if (name.isEmpty()) {
                out.println("The name cannot be blank.");
            } else if (name.length() > MAX_NAME_LENGTH) {
                out.println("Please use " + MAX_NAME_LENGTH + " characters or fewer.");
            } else if (name.contains(",")) {
                out.println("The name cannot contain a comma.");
            } else {
                return name;
            }
        }
    }

    /** Reads a rank such as "10", "Jack" or "J" (any case). */
    public Rank readRank(String prompt) {
        while (true) {
            Rank rank = Rank.fromInput(readLine(prompt));
            if (rank != null) {
                return rank;
            }
            out.println("Please enter one of: " + Rank.optionsList() + ".");
        }
    }

    /** Reads y/yes or n/no (any case), e.g. "View the high score tables? (y/n): ". */
    public boolean readYesNo(String prompt) {
        while (true) {
            String answer = readLine(prompt).trim().toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            out.println("Please enter y or n.");
        }
    }

    /**
     * Prints the prompt and reads one line.
     *
     * @throws IllegalStateException if input has ended (e.g. the input stream was closed),
     *         so the program stops cleanly instead of looping forever
     */
    private String readLine(String prompt) {
        out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("No more input available");
        }
        return scanner.nextLine();
    }
}