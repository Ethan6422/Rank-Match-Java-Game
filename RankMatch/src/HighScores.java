import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class HighScores {

    private static final String FILE_NAME = "highscores.txt";


    public static void add(Game game) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME, true);
            writer.write(game.getMatches() + "," + game.getName() + "," + game.getScore() + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("High score failed to save.");
        }
    }

    public static void show() {
        ArrayList<String[]> lines = readFile();

        for (int matches = 2; matches <= 4; matches++) {
            System.out.println("\n High scores for " + matches + " matches");
            ArrayList<String[]> table = new ArrayList<String[]>();
            for (String[] line : lines) {
                if (line[0].equals(String.valueOf(matches))) {
                    table.add(line);
                }
            }
            sortHighestFirst(table);
            if (table.size() == 0) {
                System.out.println("No scores yet");
            }
            for (int i = 0; i < table.size() && i < 5; i++) {
                System.out.println((i + 1) + ". " + table.get(i)[1] + " - " + table.get(i)[2]);
            }
        }
    }

    private static ArrayList<String[]> readFile() {
        ArrayList<String[]> lines = new ArrayList<String[]>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return lines;
        }

        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                if (parts.length == 3) {
                    lines.add(parts);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Failed to read the high score file.");
        }
        return lines;
    }

    private static void sortHighestFirst(ArrayList<String[]> table) {
        for (int i = 0; i < table.size() - 1; i++) {
            for (int j = 0; j < table.size() - 1 - i; j++) {
                double first = Double.parseDouble(table.get(j)[2]);
                double second = Double.parseDouble(table.get(j + 1)[2]);
                if (second > first) {
                    String[] temp = table.get(j);
                    table.set(j, table.get(j + 1));
                    table.set(j + 1, temp);
                }
            }
        }
    }
}