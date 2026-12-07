import java.util.Scanner;

/**
 * TEMPORARY Main for checking Level 1 works: it reads a name, target rank and guess,
 * prints them back, then deals a few cards from a shuffled deck.
 * This will be replaced later by a Main that just creates a Game and calls play().
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHelper input = new InputHelper(scanner);

        System.out.println("*****************************");
        System.out.println("*** Welcome to RankMatch ***");
        System.out.println("*****************************");
        System.out.println();

        String name = input.readName("Enter the name of player 1: ");
        Rank target = input.readRank(name + ", choose a target rank (" + Rank.optionsList() + "): ");
        int guess = input.readIntInRange(
                "How many cards do you think will be dealt before 2 cards of rank "
                        + target + " are found? ", 2, Deck.DECK_SIZE);

        System.out.println();
        System.out.println("Name: " + name);
        System.out.println("Target rank: " + target);
        System.out.println("Guess: " + guess);

        Deck deck = new Deck();
        deck.shuffle();
        System.out.println();
        System.out.println("Test deal of the first 5 cards from a shuffled deck:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Dealt: " + deck.dealTopCard());
        }
        System.out.println("Cards left in deck: " + deck.size());

        scanner.close();
    }
}