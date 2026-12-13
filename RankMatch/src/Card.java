import java.util.Random;

public class Card {

    private int rank;
    private int suit;

    private static String[] ranks = { "2", "3", "4", "5", "6", "7", "8", "9", "10",
                                      "Jack", "Queen", "King", "Ace"};
    private static String[] suits = { "Clubs", "Diamonds", "Hearts", "Spades" };

    public Card() {
        Random random = new Random();
        this.rank = random.nextInt(Card.ranks.length);
        this.suit = random.nextInt(Card.suits.length);
    }

    public Card(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getRankValue() {
        return this.rank;
    }

    // Turns what the player typed into a rank number.
    // Returns -1 if it doesn't match any rank.
    public static int parseRank(String text) {
        text = text.trim();
        for (int i = 0; i < ranks.length; i++) {
            if (ranks[i].equalsIgnoreCase(text)) {
                return i;
            }
            if (i >= 9 && ranks[i].substring(0, 1).equalsIgnoreCase(text)) {
                return i;
            }
        }
        return -1;
    }

    public String getRank() {
        return Card.ranks[this.rank];
    }

    public String getSuit() {
        return Card.suits[this.suit];
    }

    public boolean isBiggerThan(Card anotherCard) {
        return this.rank > anotherCard.rank;
    }

    public String toString() {
        return getRank() + " of " + getSuit();
    }
}