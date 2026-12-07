/**
 * ScoreEntry - one line of the high score table (Levels 5-6).
 */
public class ScoreEntry {

    // Fields:
    //   private final String name;
    //   private final int matches;   (2, 3 or 4 - decides which table it belongs to, Level 6)
    //   private final double score;

    // Methods:
    //   getters
    //   String toFileLine()                    -> e.g. "2,Adrian,4.5"
    //   static ScoreEntry fromFileLine(String) -> parse one line; throw or return null on a bad line
    //       Security: what if a name contains a comma or newline? Reject or strip it
    //       when the name is entered (InputHelper) and mention this in the Testing document.

    // Sorting (lecture B2.3: Comparable and compareTo)
    //   Change the class line to:
    //       public class ScoreEntry implements Comparable<ScoreEntry>
    //
    //   Then add a compareTo method. Collections.sort calls it to decide which of
    //   two entries goes first. It returns:
    //       -1  if THIS entry should go before the other one
    //        1  if THIS entry should go after the other one
    //        0  if they are equal
    //
    //   The spec says the highest score wins, so a bigger score goes first:
    //       public int compareTo(ScoreEntry other) {
    //           if (this.score > other.getScore()) {
    //               return -1;      // my score is higher, so I go first
    //           } else if (this.score < other.getScore()) {
    //               return 1;       // my score is lower, so I go after
    //           } else {
    //               return 0;       // same score
    //           }
    //       }
    //
    //   Now Collections.sort(list) puts the highest score at the top.
    //   Game uses this for the ranking and HighScoreTable uses it for the tables,
    //   so this is the only method to change if the order ever needs flipping.

}