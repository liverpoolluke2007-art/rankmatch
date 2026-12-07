
/**
 * The 13 card ranks, in the order the game lists them to the player
 * ("2, 3, 4, 5, 6, 7, 8, 9, 10, Jack, Queen, King, Ace").
 *
 * An enum is used rather than ints or Strings because the set of ranks is fixed:
 * an invalid rank such as "Z" or 14 cannot exist once the input has been converted.
 */
public enum Rank {
    TWO("2", "2"),
    THREE("3", "3"),
    FOUR("4", "4"),
    FIVE("5", "5"),
    SIX("6", "6"),
    SEVEN("7", "7"),
    EIGHT("8", "8"),
    NINE("9", "9"),
    TEN("10", "10"),
    JACK("J", "Jack"),
    QUEEN("Q", "Queen"),
    KING("K", "King"),
    ACE("A", "Ace");

    /** Short form the player may type, e.g. "K". */
    private final String symbol;
    /** Name shown on screen, e.g. "King" or "10". */
    private final String displayName;

    Rank(String symbol, String displayName) {
        this.symbol = symbol;
        this.displayName = displayName;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getDisplayName() {
        return displayName;
    }



    /**
     * The rank's value for comparing cards: 2 for TWO up to 14 for ACE (aces high,
     * matching the order the game lists the ranks). ordinal() is the constant's
     * position in the enum, starting at 0 for TWO.
     */


    /**
     * The rank's value for comparing cards: 2 for TWO up to 14 for ACE (aces high,
     * matching the order the game lists the ranks). ordinal() is the constant's
     * position in the enum, starting at 0 for TWO.
     */
    /**
     * The rank's value for comparing cards: 2 for TWO up to 14 for ACE (aces high,
     * matching the order the game lists the ranks). ordinal() is the constant's
     * position in the enum, starting at 0 for TWO.
     */
    public int getValue() {
        return ordinal() + 2;
    }

    /**
     * Converts what the player typed into a Rank.
     * Accepts the display name or the short symbol, ignoring case and surrounding spaces,
     * so "Jack", "jack", "J" and " j " all give JACK, and "10" gives TEN.
     *
     * @param text the player's input (may be null)
     * @return the matching Rank, or null if the text is not a valid rank
     * This is a sequential search (lecture B3.1): it checks each of the 13 ranks in turn
     * and stops at the first match, so it is O(n). A binary search would need the
     * ranks sorted by their text and only pays off for large collections; with 13
     * items a sequential search is simpler and fast enough.
     */

    public static Rank fromInput(String text) {
        if (text == null) {
            return null;
        }
        String cleaned = text.trim();
        for (Rank rank : values()) {
            if (rank.displayName.equalsIgnoreCase(cleaned) || rank.symbol.equalsIgnoreCase(cleaned)) {
                return rank;
            }
        }
        return null;
    }

    /**
     * The list of ranks shown in the prompt: "2, 3, 4, 5, 6, 7, 8, 9, 10, Jack, Queen, King, Ace".
     */
    public static String optionsList() {
        StringBuilder sb = new StringBuilder();
        for (Rank rank : values()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(rank.displayName);
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return displayName;
    }
}
