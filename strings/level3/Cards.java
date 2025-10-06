import java.util.Scanner;
class Cards {
    public static void main(String[] args) {
        String[][] deck = generateDeck();
        displayDeck(deck);
    }
    public static String[][] generateDeck() {
        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        String[][] deck = new String[4][13];
        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[i][j] = ranks[j] + " of " + suits[i];
            }
        }
        return deck;
    }
    public static void displayDeck(String[][] deck) {
        for (String[] suit : deck) {
            for (String card : suit) {
                System.out.println(card);
            }
        }
    }
}
