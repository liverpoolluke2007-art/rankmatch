/**
 * One line of the high score tables: a name, the number of matches played for
 * (which decides the table it belongs to) and the score.
 *
 * Implements Comparable so Collections.sort can put the entries in order.
 * The highest score wins, so a higher score is sorted first.
 */
public class ScoreEntry implements Comparable<ScoreEntry> {

    private final String name;
    private final int matches;
    private final double score;

    public ScoreEntry(String name, int matches, double score) {
        this.name = name;
        this.matches = matches;
        this.score = score;
    }

    public String getName() {
        return this.name;
    }

    public int getMatches() {
        return this.matches;
    }

    public double getScore() {
        return this.score;
    }

    /**
     * Decides which of two entries goes first when sorting.
     *
     * @return -1 if this entry's score is higher (so it goes first),
     *         1 if it is lower (so it goes after), and 0 if the scores are the same
     */
    @Override
    public int compareTo(ScoreEntry other) {
        if (this.score > other.getScore()) {
            return -1;
        } else if (this.score < other.getScore()) {
            return 1;
        } else {
            return 0;
        }
    }

    /** @return the line saved in the high score file, e.g. "2,Adrian,4.5" */
    public String toFileLine() {
        return this.matches + "," + this.name + "," + this.score;
    }

    /**
     * Reads one line of the high score file back into a ScoreEntry.
     *
     * @return the entry, or null if the line is not in the form "matches,name,score",
     *         or the matches are not 2, 3 or 4, so a damaged file cannot crash the game
     */
    public static ScoreEntry fromFileLine(String line) {
        if (line == null) {
            return null;
        }
        String[] parts = line.split(",");
        if (parts.length != 3) {
            return null;
        }
        try {
            int matches = Integer.parseInt(parts[0].trim());
            String name = parts[1].trim();
            double score = Double.parseDouble(parts[2].trim());
            if (matches < 2 || matches > 4 || name.isEmpty()) {
                return null;
            }
            return new ScoreEntry(name, matches, score);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** e.g. "Adrian (2 matches): 4.5" */
    @Override
    public String toString() {
        return this.name + " (" + this.matches + " matches): " + String.format("%.1f", this.score);
    }
}