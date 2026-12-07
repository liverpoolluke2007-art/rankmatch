import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

/**
 * A standard 52-card deck (no jokers) that can be shuffled and dealt from the top.
 *  There is no reset method: a new Deck is created whenever a full deck is needed.
 * Each player gets a brand new Deck, so there is no reset method.
 *
 * The cards are held in a Stack (lecture A5.1). A deck of cards behaves like a stack:
 * you only ever take the card on the top, so dealing is a pop(), which is O(1).
 * Only the traditional stack operations are used: push(), pop(), peek() and empty().
 *
 * Alternatives considered: an ArrayList (lecture A4.3), which allows access anywhere
 * in the list even though the game never needs it, or a fixed-size Card[] array like
 * the ArrayBag (lecture A3.3), which would need a separate counter for the top card.
 */
public class Deck {

    public static final int DECK_SIZE = 52;

    private Stack<Card> cards;
    private Random random;

    /** Default constructor: an ordered deck that uses a new Random for shuffling. */
    public Deck() {
        this(new Random());
    }

    /**
     * Overloaded constructor: an ordered deck using the Random supplied. Passing a Random
     * with a fixed seed makes the shuffle repeatable, which the unit tests rely on.
     * Two nested for-each loops (4 suits x 13 ranks) push each of the 52 cards once: O(n).
     */
    public Deck(Random random) {
        this.random = random;
        this.cards = new Stack<>();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                this.cards.push(new Card(rank, suit));
            }
        }
    }

    /**
     * Randomises the order of the cards.
     *
     * A stack only gives access to its top card, so the cards are popped into an
     * ArrayList, shuffled there, then pushed back onto the stack.
     *
     * The shuffle itself is the Fisher-Yates algorithm: working from the last position
     * down to position 1, pick a random position j between 0 and i (inclusive) and swap
     * the cards at i and j. Every order is equally likely and it takes one pass, so the
     * whole method is O(n).
     */
    public void shuffle() {
        ArrayList<Card> temp = new ArrayList<>();
        while (!this.cards.empty()) {
            temp.add(this.cards.pop());
        }

        for (int i = temp.size() - 1; i > 0; i--) {
            int j = this.random.nextInt(i + 1);
            swap(temp, i, j);
        }

        for (Card card : temp) {
            this.cards.push(card);
        }
    }

    /**
     * Swaps the cards at positions i and j using a temporary variable (lecture B2.1),
     * so that neither card is lost when the first one is overwritten.
     */
    private void swap(ArrayList<Card> list, int i, int j) {
        Card temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    /**
     * Removes and returns the top card: a pop() from the stack, O(1).
     *
     * @throws IllegalStateException if the deck is empty (cannot happen in a correct game,
     *         because each rank appears 4 times and at most 4 matches are needed)
     */
    public Card dealTopCard() {
        if (this.cards.empty()) {
            throw new IllegalStateException("Cannot deal from an empty deck");
        }
        return this.cards.pop();
    }

    /** @return the top card without removing it (peek), or null if the deck is empty */
    public Card peekTopCard() {
        if (this.cards.empty()) {
            return null;
        }
        return this.cards.peek();
    }

    /** @return the number of cards left */
    public int size() {
        return this.cards.size();
    }

    public boolean isEmpty() {
        return this.cards.empty();
    }

    /**
     * @return a copy of the remaining cards in a new list, bottom card first and top card
     *         last. Only used by the unit tests to check the deck's contents.
     */
    public List<Card> getCards() {
        return new ArrayList<>(this.cards);
    }
}