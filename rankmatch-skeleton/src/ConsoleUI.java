/**
 * ConsoleUI - all printing to the screen in one place.
 *
 * Separating display from logic is what the Implementation criterion calls
 * "separation of concerns". Game logic classes return data; this class shows it.
 * Uses System.out.println, print and printf (lecture A2.3).
 */
public class ConsoleUI {

    // Methods (all void, all just print):
    //   showWelcome()        - the banner of asterisks from the demo
    //   showDealing()        - "Dealing cards..."
    //   showCardDealt(Card card)                     - "Dealt: 8 of Diamonds"
    //   showMatchFound(int found, int required)      - "Match found! 1 of 3 found."
    //   showFinalScore(GameRecord r)
    //       "<name> guessed 37 cards before finding 3 matches of rank Ace."
    //       "Actual cards dealt: 38. Calculation: abs(38 - 37) / 3 = 0.3."
    //       "<name>'s final score for this turn is 0.3."
    //       Use printf with %.1f for 1 decimal place (lecture A2.3).
    //   showRanking(ArrayList<GameRecord> sortedRecords)
    //       e.g. "1. Judy final score: 2.7"  (highest score first, as the spec says)
    //   showHighScores(HighScoreTable table)
    //       Four headed tables: Overall, then 2, 3 and 4 matches, top 5 each, highest first (spec).
    //       Use printf field widths so the columns line up (lecture A2.3), e.g.
    //       System.out.printf("%-4s %-20s %6.1f%n", position + ".", name, score);
    //   showReplay(ArrayList<GameRecord> records)    - every input, every card, every score (Level 8)
    //       Players in the same order as the sorted results (as in the demo).
    //       For each player: name, target rank, matches, guess, every card dealt, final score.

}