import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Runs one full game: reads the players, plays a Round for each one in turn,
 * then shows the results, updates the high scores and offers the tables and a replay.
 */
public class Game {

    /**
     * Puts the highest score first. It turns each record into a ScoreEntry and uses
     * ScoreEntry.compareTo, so the ranking and the high score tables are always sorted
     * the same way.
     */
    private static final Comparator<GameRecord> HIGHEST_SCORE_FIRST = new Comparator<GameRecord>() {
        @Override
        public int compare(GameRecord first, GameRecord second) {
            return first.toScoreEntry().compareTo(second.toScoreEntry());
        }
    };

    private InputHelper input;
    private ConsoleUI ui;
    private HighScoreTable highScores;

    /**
     * Players take their turns one after another, first in first out, which is exactly
     * how a Queue works: add() each player as they are named, then remove() the next
     * player for each turn until the queue is empty.
     */
    private Queue<Player> turnOrder;

    /** One record per player, kept for the results, the high scores and the replay. */
    private ArrayList<GameRecord> records;

    public Game(InputHelper input, ConsoleUI ui, HighScoreTable highScores) {
        this.input = input;
        this.ui = ui;
        this.highScores = highScores;
        this.turnOrder = new LinkedList<>();
        this.records = new ArrayList<>();
    }

    /** Plays the whole game from the first question to the replay. */
    public void play() {
        ui.showWelcome();
        readPlayers();

        while (!turnOrder.isEmpty()) {
            Player player = turnOrder.remove();
            ui.showTurnStart(player.getName());
            if (player.isComputer()) {
                ((ComputerPlayer) player).makeChoices();
                ui.showComputerChoices(player);
            } else {
                readChoices(player);
            }

            Deck deck = new Deck();
            deck.shuffle();
            Round round = new Round(player, deck);
            records.add(round.play(ui));
        }

        Collections.sort(records, HIGHEST_SCORE_FIRST);
        ui.showRanking(records);

        for (GameRecord record : records) {
            highScores.addEntry(record.toScoreEntry());
        }
        highScores.save();

        System.out.println();
        if (input.readYesNo("View the high score tables? (y/n): ")) {
            ui.showHighScores(highScores);
        }
        System.out.println();
        if (input.readYesNo("View a replay? (y/n): ")) {
            ui.showReplay(records);
        }
    }

    /** Asks how many players there are and their names, and adds them to the queue. */
    private void readPlayers() {
        int numberOfPlayers = input.readIntInRange("How many players? (1-4): ", 1, 4);
        for (int i = 1; i <= numberOfPlayers; i++) {
            String name = input.readName("Enter the name of player " + i + ": ");
            if (isComputerName(name)) {
                turnOrder.add(new ComputerPlayer());
            } else {
                turnOrder.add(new Player(name));
            }
        }
    }

    /**
     * Asks a human player for their target rank, matches and guess, in that order.
     * The guess must be at least the number of matches, as fewer cards can never be dealt.
     */
    private void readChoices(Player player) {
        Rank rank = input.readRank(player.getName() + ", choose a target rank ("
                + Rank.optionsList() + "): ");
        int matches = input.readIntInRange("How many rank matches are required? (2-4): ", 2, 4);
        int guess = input.readIntInRange("How many cards do you think will be dealt before "
                + matches + " cards of rank " + rank + " are found? ", matches, Deck.DECK_SIZE);
        player.setTargetRank(rank);
        player.setMatchesRequired(matches);
        player.setGuess(guess);
    }

    /** @return true for "Computer", "comp" or "cpu", in any case */
    public static boolean isComputerName(String name) {
        String lower = name.trim().toLowerCase();
        return lower.equals("computer") || lower.equals("comp") || lower.equals("cpu");
    }
}