/**
 * One player's name and the choices they make for their turn:
 * the target rank, how many matches are required, and their guess.
 *
 * ComputerPlayer extends this class and fills in the same fields itself.
 */
public class Player {

    private String name;
    private Rank targetRank;
    private int matchesRequired;
    private int guess;

    /** Default constructor: a player with no name and no choices made yet. */
    public Player() {
        this.name = "";
        this.targetRank = null;
        this.matchesRequired = 2;
        this.guess = 0;
    }

    /** Creates a player with a name. The choices are set later with the setters. */
    public Player(String name) {
        this();
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Rank getTargetRank() {
        return this.targetRank;
    }

    public void setTargetRank(Rank targetRank) {
        this.targetRank = targetRank;
    }

    public int getMatchesRequired() {
        return this.matchesRequired;
    }

    public void setMatchesRequired(int matchesRequired) {
        this.matchesRequired = matchesRequired;
    }

    public int getGuess() {
        return this.guess;
    }

    public void setGuess(int guess) {
        this.guess = guess;
    }

    /** @return false, because a human types in their own choices */
    public boolean isComputer() {
        return false;
    }

    /** e.g. "Judy (target 10, 3 matches, guess 17)" */
    @Override
    public String toString() {
        return this.name + " (target " + this.targetRank + ", " + this.matchesRequired
                + " matches, guess " + this.guess + ")";
    }
}