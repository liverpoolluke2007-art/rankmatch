import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

/**
 * The high scores, kept in a text file so they last between runs of the program.
 * There is a separate table for 2, 3 and 4 matches, plus an overall table.
 *
 * The tables are held in a HashMap keyed by the number of matches, so
 * tables.get(matches) goes straight to the right list without an if statement
 * to choose between three separate lists.
 */
public class HighScoreTable {

    public static final int TOP_ENTRIES = 5;

    private String fileName;
    private HashMap<Integer, ArrayList<ScoreEntry>> tables;

    /** Creates an empty table for 2, 3 and 4 matches, then loads any saved scores. */
    public HighScoreTable(String fileName) {
        this.fileName = fileName;
        this.tables = new HashMap<>();
        for (int matches = 2; matches <= 4; matches++) {
            this.tables.put(matches, new ArrayList<>());
        }
        load();
    }

    /**
     * Reads every saved score from the file. If the file does not exist yet (the first
     * time the game is played) the tables simply stay empty. Damaged lines are skipped.
     */
    public void load() {
        try {
            Scanner fileReader = new Scanner(new File(this.fileName));
            while (fileReader.hasNextLine()) {
                ScoreEntry entry = ScoreEntry.fromFileLine(fileReader.nextLine());
                if (entry != null) {
                    this.tables.get(entry.getMatches()).add(entry);
                }
            }
            fileReader.close();
        } catch (FileNotFoundException e) {
            // No high score file yet, so start with empty tables.
        }
    }

    /** Writes every score to the file, replacing what was there before. */
    public void save() {
        try {
            FileWriter writer = new FileWriter(this.fileName);
            for (int matches : this.tables.keySet()) {
                for (ScoreEntry entry : this.tables.get(matches)) {
                    writer.write(entry.toFileLine() + "\n");
                }
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Sorry, the high scores could not be saved.");
        }
    }

    /** Adds a score to the table for its number of matches. */
    public void addEntry(ScoreEntry entry) {
        if (this.tables.containsKey(entry.getMatches())) {
            this.tables.get(entry.getMatches()).add(entry);
        }
    }

    /**
     * @return at most howMany entries for the given number of matches, highest score first
     *         (an empty list if there is no table for that number)
     */
    public ArrayList<ScoreEntry> getTop(int matches, int howMany) {
        ArrayList<ScoreEntry> all = new ArrayList<>();
        if (this.tables.containsKey(matches)) {
            all.addAll(this.tables.get(matches));
        }
        return topOf(all, howMany);
    }

    /** @return at most howMany entries from all three tables together, highest score first */
    public ArrayList<ScoreEntry> getTopOverall(int howMany) {
        ArrayList<ScoreEntry> all = new ArrayList<>();
        for (int matches : this.tables.keySet()) {
            all.addAll(this.tables.get(matches));
        }
        return topOf(all, howMany);
    }

    /**
     * Sorts the list with Collections.sort, which uses ScoreEntry.compareTo, and returns
     * the first howMany entries. Collections.sort is O(n log n), whereas a bubble sort
     * would be O(n^2), and the file grows with every game played.
     */
    private ArrayList<ScoreEntry> topOf(ArrayList<ScoreEntry> entries, int howMany) {
        Collections.sort(entries);
        ArrayList<ScoreEntry> top = new ArrayList<>();
        for (int i = 0; i < entries.size() && i < howMany; i++) {
            top.add(entries.get(i));
        }
        return top;
    }
}