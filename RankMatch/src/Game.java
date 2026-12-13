import java.util.ArrayList;

public class Game {

    private String name;
    private int rank;
    private int matches;
    private int guess;
    private double score;
    private ArrayList<Card> dealt = new ArrayList<Card>();

    public Game(String name, int rank, int matches, int guess) {
        this.name = name;
        this.rank = rank;
        this.matches = matches;
        this.guess = guess;
    }

    // Plays the whole game
    public void play() {
        Deck deck = new Deck();
        int found = 0;

        while (found < matches) {
            Card card = deck.deal();
            dealt.add(card);
            if (card.getRankValue() == rank) {
                found++;
            }
        }

        double difference = guess - dealt.size();
        score = Math.round(difference / matches * 10) / 10.0;
    }

    public String getName() {
        return name;
    }

    public int getMatches() {
        return matches;
    }

    public double getScore() {
        return score;
    }

    public int getCardsDealt() {
        return dealt.size();
    }

    public String getRankName() {
        return new Card(rank, 0).getRank();
    }

    // Replay of the game
    public String toString() {
        String text = "Player: " + name + "\n";
        text += "Rank: " + getRankName() + "\n";
        text += "Matches required: " + matches + "\n";
        text += "Guess: " + guess + "\n";
        text += "Cards dealt:\n";
        for (int i = 0; i < dealt.size(); i++) {
            text += "  " + (i + 1) + ". " + dealt.get(i) + "\n";
        }
        text += "Guess - cards dealt = " + (guess - dealt.size()) + "\n";
        text += "Score: " + String.format("%.1f", score) + "\n";
        return text;
    }
}