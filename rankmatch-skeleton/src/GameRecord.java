/**
 * GameRecord - everything that happened in one player's turn (Levels 4, 5, 8).
 *
 * Used to pick the winner (Level 4), feed the high score table (Level 5),
 * and print the replay (Level 8: "all values entered, all cards dealt, and the final scores").
 */
public class GameRecord {

    // Instance variables (private, set once in the constructor):
    //   private String playerName;
    //   private Rank targetRank;
    //   private int matchesRequired;
    //   private int guess;
    //   private ArrayList<Card> cardsDealt;   (lecture A4.3 - kept in the order dealt)
    //       Why not a Queue? Removing from a queue empties it, and the replay may be viewed
    //       more than once. An ArrayList can be looped over with for-each as often as needed.
    //   private double score;

    // Constructor: takes all of the above.

    // Accessor methods for each, plus:
    //   public int getNumberOfCardsDealt()   -> cardsDealt.size()
    //   public String toString()             -> one-line summary, e.g. "Judy final score: 2.7"

}