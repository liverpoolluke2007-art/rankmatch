import java.util.ArrayList;

/**
 * Everything that happened in one player's turn: their choices, every card dealt
 * in order, and the final score. Used to rank the players, to add to the high
 * score tables and to show the replay.
 *
 * The cards are kept in an ArrayList rather than a Queue, because reading a queue
 * empties it, while the replay needs to loop over the cards without removing them.
 */
public class GameRecord {

    private String playerName;
    private Rank targetRank;
    private int matchesRequired;
    private int guess;
    private ArrayList<Card> cardsDealt;
    private double score;

    public GameRecord(String playerName, Rank targetRank, int matchesRequired, int guess,
                      ArrayList<Card> cardsDealt, double score) {
        this.playerName = playerName;
        this.targetRank = targetRank;
        this.matchesRequired = matchesRequired;
        this.guess = guess;
        this.cardsDealt = cardsDealt;
        this.score = score;
    }

    public String getPlayerName() {
        return this.playerName;
    }

    public Rank getTargetRank() {
        return this.targetRank;
    }

    public int getMatchesRequired() {
        return this.matchesRequired;
    }

    public int getGuess() {
        return this.guess;
    }

    public ArrayList<Card> getCardsDealt() {
        return this.cardsDealt;
    }

    public double getScore() {
        return this.score;
    }

    /** @return how many cards were dealt before the last match was found */
    public int getNumberOfCardsDealt() {
        return this.cardsDealt.size();
    }

    /**
     * @return this turn as a high score entry. Game also uses it to sort the players,
     *         so ScoreEntry.compareTo is the only place that decides the order.
     */
    public ScoreEntry toScoreEntry() {
        return new ScoreEntry(this.playerName, this.matchesRequired, this.score);
    }

    /** e.g. "Judy final score: 2.7" */
    @Override
    public String toString() {
        return this.playerName + " final score: " + String.format("%.1f", this.score);
    }
}