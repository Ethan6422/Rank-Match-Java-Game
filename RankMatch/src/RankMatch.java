import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RankMatch {

    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        boolean playAgain = true;
        while (playAgain) {
            playRound();
            playAgain = askYesNo("\nPlay again? (y/n): ");
        }
        System.out.println("Thanks for playing!");
    }

    // One full round
    private static void playRound() {
        int numPlayers = readNumber("How many players? (1-4): ", 1, 4);
        ArrayList<Game> games = new ArrayList<Game>();

        for (int i = 1; i <= numPlayers; i++) {
            System.out.println("\n=== Player " + i + " ===");
            Game game = setUpGame();
            game.play();
            System.out.println(game.getName() + " needed " + game.getCardsDealt()
                    + " cards. Score: " + String.format("%.1f", game.getScore()));
            games.add(game);
        }

        if (numPlayers > 1) {
            showWinner(games);
        }

        for (Game game : games) {
            HighScores.add(game);
        }

        if (askYesNo("\nView the high score table? (y/n): ")) {
            HighScores.show();
        }

        if (askYesNo("\nView the replay? (y/n): ")) {
            for (Game game : games) {
                System.out.println("\n" + game);
            }
        }
    }

    private static void showWinner(ArrayList<Game> games) {
        double highest = games.get(0).getScore();
        for (Game game : games) {
            if (game.getScore() > highest) {
                highest = game.getScore();
            }
        }

        // More than one player can have the top score
        String winners = "";
        for (Game game : games) {
            if (game.getScore() == highest) {
                if (!winners.equals("")) {
                    winners += " and ";
                }
                winners += game.getName();
            }
        }
        System.out.println("\nWinner: " + winners + " with a score of " + String.format("%.1f", highest));
    }

    private static Game setUpGame() {
        String name = "";
        while (name.equals("")) {
            System.out.print("Player name: ");
            // Commas break the high score file so they get removed
            name = keyboard.nextLine().replace(",", "").trim();
        }

        if (name.equalsIgnoreCase("Computer")) {
            return setUpComputerGame();
        }

        int matches = readNumber("Rank matches required (2-4): ", 2, 4);

        int rank = -1;
        while (rank == -1) {
            System.out.print("Rank to search for (2-10, J, Q, K, A): ");
            rank = Card.parseRank(keyboard.nextLine());
        }

        int guess = readNumber("Guess how many cards will be dealt (1-52): ", 1, 52);
        return new Game(name, rank, matches, guess);
    }

    private static Game setUpComputerGame() {
        Random random = new Random();
        int matches = random.nextInt(3) + 2;
        int rank = random.nextInt(13);
        int guess = (int) Math.round(matches * 53.0 / 5);

        Game game = new Game("Computer", rank, matches, guess);
        System.out.println("Computer picked rank " + game.getRankName() + ", " + matches
                + " matches and a guess of " + guess);
        return game;
    }

    private static int readNumber(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String input = keyboard.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // not a number, so just ask again below
            }
            System.out.println("Please enter a number from " + min + " to " + max);
        }
    }

    private static boolean askYesNo(String message) {
        System.out.print(message);
        String answer = keyboard.nextLine().trim();
        return answer.equalsIgnoreCase("y");
    }
}