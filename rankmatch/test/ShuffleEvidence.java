import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * Shuffles a three-card deck (A, B, C) many times with two methods and counts
 * how often each of the 6 possible orders appears.
 * A fair shuffle should give each order about TRIALS / 6 times.
 */
public class ShuffleEvidence {

    private static final int TRIALS = 60000;
    private static final String[] ORDERS = {"ABC", "ACB", "BAC", "BCA", "CAB", "CBA"};

    public static void main(String[] args) {
        Random random = new Random();
        HashMap<String, Integer> fisherYatesCounts = new HashMap<>();
        HashMap<String, Integer> naiveCounts = new HashMap<>();

        for (int t = 0; t < TRIALS; t++) {
            addOne(fisherYatesCounts, fisherYates(newDeck(), random));
            addOne(naiveCounts, naive(newDeck(), random));
        }

        System.out.println("Each order should appear about " + (TRIALS / 6) + " times.");
        System.out.printf("%-6s %12s %12s%n", "Order", "Fisher-Yates", "Naive");
        for (String order : ORDERS) {
            System.out.printf("%-6s %12d %12d%n", order,
                    getCount(fisherYatesCounts, order), getCount(naiveCounts, order));
        }
    }

    private static ArrayList<String> newDeck() {
        ArrayList<String> deck = new ArrayList<>();
        deck.add("A");
        deck.add("B");
        deck.add("C");
        return deck;
    }

    /** Fisher-Yates: swap position i with a random position from 0 to i. */
    private static String fisherYates(ArrayList<String> deck, Random random) {
        for (int i = deck.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            swap(deck, i, j);
        }
        return toText(deck);
    }

    /** Naive: swap every position with a random position anywhere in the deck. */
    private static String naive(ArrayList<String> deck, Random random) {
        for (int i = 0; i < deck.size(); i++) {
            int j = random.nextInt(deck.size());
            swap(deck, i, j);
        }
        return toText(deck);
    }

    private static void swap(ArrayList<String> deck, int i, int j) {
        String temp = deck.get(i);
        deck.set(i, deck.get(j));
        deck.set(j, temp);
    }

    private static String toText(ArrayList<String> deck) {
        String text = "";
        for (String card : deck) {
            text = text + card;
        }
        return text;
    }

    private static void addOne(HashMap<String, Integer> counts, String order) {
        if (counts.containsKey(order)) {
            counts.put(order, counts.get(order) + 1);
        } else {
            counts.put(order, 1);
        }
    }

    private static int getCount(HashMap<String, Integer> counts, String order) {
        if (counts.containsKey(order)) {
            return counts.get(order);
        }
        return 0;
    }
}



















