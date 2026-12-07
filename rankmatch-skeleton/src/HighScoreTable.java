/**
 * HighScoreTable - stores scores in a text file across runs (Level 5),
 * with separate tables for 2, 3 and 4 matches, showing the top 5 of each (Level 6).
 * The demo also shows an overall table (top 5 across all games), so there are
 * four tables on screen: Overall, 2 matches, 3 matches, 4 matches.
 * Highest score first (spec: "descending order of score").
 */
public class HighScoreTable {

    // Instance variables:
    //   private String fileName;   (e.g. "highscores.txt"; tests pass a different name)
    //   private HashMap<Integer, ArrayList<ScoreEntry>> tables;
    //       Hashing (lecture B3.3): the key is the number of matches (2, 3 or 4) and the
    //       value is that table's ArrayList (lecture A4.3). tables.get(matches) goes
    //       straight to the right table with no searching: O(1).
    //       Use put() to create each list, get() to read it, containsKey() to check a key,
    //       and keySet() to loop over the tables when saving.

    // Constructor:
    //   public HighScoreTable(String fileName)
    //       -> create the HashMap, put() an empty ArrayList for 2, 3 and 4, then load()

    // public void load()   - reading a text file, lecture A2.3
    //   - Scanner fileReader = new Scanner(new File(fileName));
    //   - while (fileReader.hasNextLine()) { read a line, ScoreEntry.fromFileLine(line),
    //       add it to the right list with tables.get(entry.getMatches()).add(entry) }
    //   - catch (FileNotFoundException e): first run, no file yet -> start with empty tables.
    //   - Skip any line that fromFileLine cannot read (corrupt line) instead of crashing.
    //   - Close the Scanner when finished.

    // public void save()   - writing a text file, lecture A2.3
    //   - FileWriter writer = new FileWriter(fileName);   (false = overwrite the whole file)
    //   - for each key in tables.keySet(), for each entry in that list:
    //         writer.write(entry.toFileLine() + "\n");
    //   - catch (IOException e): print a friendly message; the game carries on.
    //   - Close the FileWriter.

    // public void addEntry(ScoreEntry entry)
    //   - tables.get(entry.getMatches()).add(entry)
    //   - Called for every player once ALL players have played (spec, Level 5).

    // public ArrayList<ScoreEntry> getTopOverall(int howMany)
    //   - The demo also shows an OVERALL table across all match counts.
    //   - Build a new ArrayList, addAll() of the 2, 3 and 4 lists, Collections.sort, top 5.
    //
    // public ArrayList<ScoreEntry> getTop(int matches, int howMany)
    //   - Collections.sort(list) - uses ScoreEntry.compareTo, highest score first (lecture B2.3)
    //   - Return a new ArrayList with at most howMany (5) entries.
    //   - Design doc: Collections.sort is O(n log n) and stable (lecture B2.2). Bubble sort
    //     (B2.1) would work for a few entries but is O(n^2), so it was rejected.
    //   - Returning data (not printing) keeps it testable; ConsoleUI does the printing.

}