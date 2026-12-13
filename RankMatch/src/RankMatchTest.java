import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashSet;

import org.junit.jupiter.api.Test;

public class RankMatchTest {

    private static final int TWO = 0, FOUR = 2, FIVE = 3, SIX = 4, SEVEN = 5, EIGHT = 6,
                             NINE = 7, KING = 11, ACE = 12;
    private static final int CLUBS = 0, DIAMONDS = 1, HEARTS = 2, SPADES = 3;


    @Test
    public void parseRankAcceptsNumbersNamesAndLetters() {
        assertEquals(0, Card.parseRank("2"));
        assertEquals(8, Card.parseRank("10"));
        assertEquals(9, Card.parseRank("J"));
        assertEquals(10, Card.parseRank("queen"));
        assertEquals(11, Card.parseRank("k"));
        assertEquals(11, Card.parseRank("KING"));
        assertEquals(12, Card.parseRank("  a  "));
    }


    @Test
    public void parseRankRejectsInvalidInput() {
        assertEquals(-1, Card.parseRank(""));
        assertEquals(-1, Card.parseRank("1"));
        assertEquals(-1, Card.parseRank("11"));
        assertEquals(-1, Card.parseRank("x"));
        assertEquals(-1, Card.parseRank("Kings"));
        assertEquals(-1, Card.parseRank("K,Q"));
    }


    @Test
    public void newDeckHas52UniqueCardsThenRunsOut() {
        Deck deck = new Deck();
        HashSet<String> seen = new HashSet<String>();
        for (int i = 0; i < 52; i++) {
            Card card = deck.deal();
            assertNotNull(card);
            seen.add(card.toString());
        }
        assertEquals(52, seen.size());
        assertNull(deck.deal());
    }


    @Test
    public void newDeckHasFourOfEachRank() {
        Deck deck = new Deck();
        int[] counts = new int[13];
        for (int i = 0; i < 52; i++) {
            counts[deck.deal().getRankValue()]++;
        }
        for (int rank = 0; rank < 13; rank++) {
            assertEquals(4, counts[rank]);
        }
    }


    @Test
    public void rankNameIsReportedForReplay() {
        assertEquals("King", new Game("Test", KING, 2, 10).getRankName());
        assertEquals("2", new Game("Test", TWO, 2, 10).getRankName());
        assertEquals("Ace", new Game("Test", ACE, 2, 10).getRankName());
    }


    @Test
    public void randomGamesAlwaysEndWithinTheDeck() {
        for (int matches = 2; matches <= 4; matches++) {
            for (int rank = 0; rank < 13; rank++) {
                Game game = new Game("Test", rank, matches, 20);
                game.play();
                assertTrue(game.getCardsDealt() >= matches);
                assertTrue(game.getCardsDealt() <= 52);
            }
        }
    }


    // ------------------------------------------------- Test code (not a pass/fail test)

    // Plays 100,000 games for each number of matches and prints the average number of
    // cards dealt. With 4 cards of the rank in a 52 card deck, the k-th match is expected
    // at card k * 53 / 5, which is the formula the Computer player uses for its guess.
    @Test
    public void averageCardsDealtMatchesComputerGuessFormula() {
        int games = 100000;
        for (int matches = 2; matches <= 4; matches++) {
            long total = 0;
            for (int i = 0; i < games; i++) {
                Game game = new Game("Test", 11, matches, 20);
                game.play();
                total += game.getCardsDealt();
            }
            double average = (double) total / games;
            double expected = matches * 53.0 / 5;
            System.out.printf("Matches %d: average cards dealt %.2f, expected %.2f%n",
                    matches, average, expected);
            assertEquals(expected, average, 0.3);
        }
    }
}