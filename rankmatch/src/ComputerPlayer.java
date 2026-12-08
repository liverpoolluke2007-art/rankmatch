import java.util.Random;

/**
 * A player that makes its own choices, created when a player is named
 * "Computer", "comp" or "cpu" (any case).
 *
 * It extends Player because it has exactly the same name, rank, matches and guess;
 * only the way those choices are made is different. Game can then treat it like
 * any other Player.
 */
public class ComputerPlayer extends Player {

    private Random random;

    /** Default constructor: uses a new Random, so every game is different. */
    public ComputerPlayer() {
        this(new Random());
    }

    /**
     * Overloaded constructor: uses the Random supplied. A Random with a fixed seed
     * gives the same choices every time, which makes the computer testable.
     */
    public ComputerPlayer(Random random) {
        super("Computer");
        this.random = random;
    }

    /** @return true, so Game knows not to ask for any input */
    @Override
    public boolean isComputer() {
        return true;
    }

    /**
     * Picks a random number of matches (2, 3 or 4) and a random target rank,
     * then sets the guess to the average number of cards needed.
     */
    public void makeChoices() {
        int matches = this.random.nextInt(3) + 2;
        Rank rank = Rank.values()[this.random.nextInt(Rank.values().length)];
        setMatchesRequired(matches);
        setTargetRank(rank);
        setGuess(calculateGuess(matches));
    }

    /**
     * The average number of cards dealt before the given number of matches is found.
     * The 4 cards of the target rank split the other 48 cards into 5 gaps that are
     * equal on average, so the k-th match is expected at card k * 53 / 5
     * (about 10.6, 21.2 and 31.8 for 1, 2 and 3 matches), rounded to a whole number.
     */
    public static int calculateGuess(int matches) {
        return (int) Math.round(matches * (Deck.DECK_SIZE + 1) / 5.0);
    }
}