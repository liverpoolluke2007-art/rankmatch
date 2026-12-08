import java.util.ArrayList;

/**
 * One player's turn: deal cards from their own deck until the required number of
 * cards of the target rank have been found, then work out the score.
 *
 * Round only decides what happens; it asks ConsoleUI to show each step on screen.
 */
public class Round {

    private Player player;
    private Deck deck;
    private int cardsDealt;
    private int matchesFound;
    private ArrayList<Card> dealtCards;

    /** @param deck a new, shuffled deck for this player only */
    public Round(Player player, Deck deck) {
        this.player = player;
        this.deck = deck;
        this.cardsDealt = 0;
        this.matchesFound = 0;
        this.dealtCards = new ArrayList<>();
    }

    /**
     * Plays the turn. A while loop is used because the number of cards needed is not
     * known in advance. It always stops, because each rank appears 4 times in the deck
     * and at most 4 matches are required.
     *
     * @param ui shows each card and match as it happens
     * @return a record of the turn, including every card dealt and the score
     */
    public GameRecord play(ConsoleUI ui) {
        Rank target = this.player.getTargetRank();
        int matchesRequired = this.player.getMatchesRequired();

        ui.showDealing();
        while (this.matchesFound < matchesRequired) {
            Card card = this.deck.dealTopCard();
            this.dealtCards.add(card);
            this.cardsDealt++;
            ui.showCardDealt(card);
            if (card.matchesRank(target)) {
                this.matchesFound++;
                ui.showMatchFound(this.matchesFound, matchesRequired);
            }
        }

        double score = calculateScore(this.player.getGuess(), this.cardsDealt, matchesRequired);
        GameRecord record = new GameRecord(this.player.getName(), target, matchesRequired,
                this.player.getGuess(), this.dealtCards, score);
        ui.showFinalScore(record);
        return record;
    }

    /**
     * Score = the difference between the guess and the cards dealt, divided by the
     * number of matches, rounded to 1 decimal place. For example guess 16, dealt 7,
     * 2 matches gives 9 / 2 = 4.5.
     *
     * The absolute difference is used so that guessing too high or too low by the same
     * amount gives the same score. Dividing by a double avoids integer division
     * (9 / 2 would give 4 with ints). The score is rounded here, rather than only when
     * it is shown, so that the ranking, the ties and the high score file all use
     * exactly the score the player sees.
     */
    public static double calculateScore(int guess, int cardsDealt, int matches) {
        double score = Math.abs(guess - cardsDealt) / (double) matches;
        return Math.round(score * 10) / 10.0;
    }
}