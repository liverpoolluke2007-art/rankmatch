/**
 * ComputerPlayer - a Player that makes its own choices (Level 7).
 *
 * Uses inheritance (lecture A1.2): "public class ComputerPlayer extends Player".
 * A ComputerPlayer IS-A Player, so Game can treat it exactly like any other player
 * (polymorphism), and only the way the choices are made is different.
 *
 * Created by Game when the name typed is "Computer", "comp" or "cpu" (any case).
 * The game must then play and show the score with NO further input.
 */
public class ComputerPlayer extends Player {

    // Instance variable:
    //   private Random random;   (lecture A2.1; injectable for tests, like Deck)

    // Constructors:
    //   public ComputerPlayer()               -> super("Computer"); random = new Random()
    //   public ComputerPlayer(Random random)  -> super("Computer"); for tests with a fixed seed

    // @Override public boolean isComputer()  -> true

    // public void makeChoices()
    //   Fills in the inherited fields with the setters:
    //   - setMatchesRequired(random.nextInt(3) + 2)                -> 2, 3 or 4
    //   - setTargetRank(Rank.values()[random.nextInt(13)])         -> any rank
    //   - setGuess(calculateGuess(matches))
    //
    // public static int calculateGuess(int matches)   (static helper, lecture A1.3)
    //   The expected position of the k-th match among 52 cards with 4 of the rank is
    //   k * 53 / 5 (about 10.6, 21.2, 31.8). Round it with Math.round. This is O(1),
    //   like "Algorithm C" in lecture B1.1. Under the spec's "highest score wins" rule
    //   an extreme guess (e.g. 52) would score more, but the expected value is a real
    //   prediction - this is noted as a scoring issue in the design document.
    //   (The demo's Computer guessed 37 for 3 matches, so it may add some randomness:
    //   you could add random.nextInt(7) - 3.)

}