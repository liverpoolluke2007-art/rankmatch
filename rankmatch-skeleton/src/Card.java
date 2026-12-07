import java.util.Objects;

/**
 * One playing card: a Rank and a Suit.
 *
 * Immutable (final fields, no setters) because a card never changes once created,
 * which also makes it safe to keep the same Card objects in the replay record.
 *
 * Implements Comparable (as in lecture B2.1) so cards can be compared by rank value.
 * Note: compareTo only looks at rank, while equals also checks suit, so two cards of
 * the same rank but different suits compare as 0 but are not equal.
 */
public final class Card implements Comparable<Card> {

    private final Rank rank;
    private final Suit suit;

    /**
     * Creates a card. There is no default constructor because a card without a
     * rank and suit would not make sense.
     *
     * @throws IllegalArgumentException if rank or suit is null
     */
    public Card(Rank rank, Suit suit) {
        if (rank == null || suit == null) {
            throw new IllegalArgumentException("A card needs both a rank and a suit");
        }
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() {
        return this.rank;
    }

    public Suit getSuit() {
        return this.suit;
    }

    /**
     * @return true if this card has the target rank
     */
    public boolean matchesRank(Rank target) {
        return this.rank == target;
    }

    /** @return the rank value of this card, 2 (Two) to 14 (Ace) */
    public int getRankValue() {
        return this.rank.getValue();
    }

    /**
     * Compares cards by rank value.
     *
     * @return 1 if this card's rank is higher than the other card's,
     *         -1 if it is lower, and 0 if the ranks are the same
     */
    @Override
    public int compareTo(Card anotherCard) {
        if (this.getRankValue() > anotherCard.getRankValue()) {
            return 1;
        } else if (this.getRankValue() < anotherCard.getRankValue()) {
            return -1;
        } else {
            return 0;
        }
    }

    /** e.g. "8 of Diamonds", "Jack of Hearts". */
    @Override
    public String toString() {
        return this.rank.getDisplayName() + " of " + this.suit.getDisplayName();
    }

    /**
     * Two cards are equal if they have the same rank AND suit (compare with lecture A3.3,
     * where two Buildings are equal if they have the same address).
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Card)) {
            return false;
        }
        Card card = (Card) other;
        return rank == card.rank && suit == card.suit;
    }

    /**
     * Java requires that equal objects return the same hash code. This is needed
     * so cards can be stored in a HashSet or used as HashMap keys (lecture B3.3).
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.rank, this.suit);
    }
}