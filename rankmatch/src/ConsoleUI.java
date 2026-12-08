import java.util.ArrayList;

/**
 * All of the game's screen output in one place. The game logic classes decide what
 * happens and this class shows it, so the logic can be tested without reading the screen.
 */
public class ConsoleUI {

    public void showWelcome() {
        System.out.println("****************************");
        System.out.println("*** Welcome to RankMatch ***");
        System.out.println("****************************");
        System.out.println();
    }

    /** e.g. "--- Judy's turn ---" */
    public void showTurnStart(String name) {
        System.out.println();
        System.out.println("--- " + name + "'s turn ---");
    }

    /** Shows what the computer chose, as it does not type anything in. */
    public void showComputerChoices(Player computer) {
        System.out.println(computer.getName() + " chose target rank " + computer.getTargetRank()
                + " with " + computer.getMatchesRequired() + " matches required.");
        System.out.println(computer.getName() + " guesses " + computer.getGuess()
                + " cards will be dealt before " + computer.getMatchesRequired()
                + " cards of rank " + computer.getTargetRank() + " are found.");
    }

    public void showDealing() {
        System.out.println("Dealing cards...");
    }

    /** e.g. "Dealt: 8♦" */
    public void showCardDealt(Card card) {
        System.out.println("Dealt: " + card);
    }

    /** e.g. "Match found! 1 of 3 found." */
    public void showMatchFound(int found, int required) {
        System.out.println("Match found! " + found + " of " + required + " found.");
    }

    /** Shows the guess, the cards dealt, how the score was worked out and the score. */
    public void showFinalScore(GameRecord record) {
        String name = record.getPlayerName();
        System.out.println(name + " guessed " + record.getGuess() + " cards before finding "
                + record.getMatchesRequired() + " matches of rank " + record.getTargetRank() + ".");
        System.out.printf("Actual cards dealt: %d. Calculation: abs(%d - %d) / %d = %.1f.%n",
                record.getNumberOfCardsDealt(), record.getNumberOfCardsDealt(),
                record.getGuess(), record.getMatchesRequired(), record.getScore());
        System.out.printf("%s's final score for this turn is %.1f.%n", name, record.getScore());
    }

    /**
     * Shows every player in order, e.g. "1. Judy final score: 2.7", then the winner.
     * Players with the same score share a position, and if more than one player has
     * the top score they are joint winners.
     *
     * @param sortedRecords the players' records, highest score first
     */
    public void showRanking(ArrayList<GameRecord> sortedRecords) {
        System.out.println();
        System.out.println("=== Results ===");
        int position = 1;
        for (int i = 0; i < sortedRecords.size(); i++) {
            GameRecord record = sortedRecords.get(i);
            if (i > 0 && record.getScore() != sortedRecords.get(i - 1).getScore()) {
                position = i + 1;
            }
            System.out.println(position + ". " + record);
        }

        if (sortedRecords.size() == 1) {
            return;
        }
        double bestScore = sortedRecords.get(0).getScore();
        String winners = sortedRecords.get(0).getPlayerName();
        int winnerCount = 1;
        for (int i = 1; i < sortedRecords.size(); i++) {
            if (sortedRecords.get(i).getScore() == bestScore) {
                winners = winners + " and " + sortedRecords.get(i).getPlayerName();
                winnerCount++;
            }
        }
        System.out.println();
        if (winnerCount == 1) {
            System.out.printf("The winner is %s with a score of %.1f!%n", winners, bestScore);
        } else {
            System.out.printf("It's a tie! The joint winners are %s with a score of %.1f!%n",
                    winners, bestScore);
        }
    }

    /** Shows the overall table, then the tables for 2, 3 and 4 matches. */
    public void showHighScores(HighScoreTable table) {
        int top = HighScoreTable.TOP_ENTRIES;
        showTable("OVERALL - top " + top, table.getTopOverall(top));
        for (int matches = 2; matches <= 4; matches++) {
            showTable(matches + " MATCHES - top " + top, table.getTop(matches, top));
        }
    }

    /** printf field widths keep the columns lined up whatever the length of the name. */
    private void showTable(String heading, ArrayList<ScoreEntry> entries) {
        System.out.println();
        System.out.println("=== " + heading + " ===");
        if (entries.isEmpty()) {
            System.out.println("No scores yet.");
            return;
        }
        System.out.printf("%-4s %-20s %-8s %6s%n", "Pos", "Name", "Matches", "Score");
        for (int i = 0; i < entries.size(); i++) {
            ScoreEntry entry = entries.get(i);
            System.out.printf("%-4s %-20s %-8d %6.1f%n",
                    (i + 1) + ".", entry.getName(), entry.getMatches(), entry.getScore());
        }
    }

    /**
     * Replays the game: for each player, in the order of the results, every value they
     * chose, every card dealt (matches are marked) and their final score.
     */
    public void showReplay(ArrayList<GameRecord> records) {
        System.out.println();
        System.out.println("=== Replay ===");
        for (GameRecord record : records) {
            System.out.println();
            System.out.println("Player: " + record.getPlayerName());
            System.out.println("Target rank: " + record.getTargetRank());
            System.out.println("Matches required: " + record.getMatchesRequired());
            System.out.println("Guess: " + record.getGuess());
            System.out.println("Cards dealt:");
            int cardNumber = 1;
            for (Card card : record.getCardsDealt()) {
                if (card.matchesRank(record.getTargetRank())) {
                    System.out.println("  " + cardNumber + ". " + card + "  <- match");
                } else {
                    System.out.println("  " + cardNumber + ". " + card);
                }
                cardNumber++;
            }
            System.out.printf("Final score: abs(%d - %d) / %d = %.1f%n",
                    record.getNumberOfCardsDealt(), record.getGuess(),
                    record.getMatchesRequired(), record.getScore());
        }
    }
}