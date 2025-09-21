import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * A simple driver program to demonstrate the functionality of the GrammarSolver class.
 * It reads a grammar file, creates a GrammarSolver instance, and generates
 * random sentences.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the CS 312 Grammar Solver!");
        System.out.println();

        try {
            // 1. Read the grammar file into a list of strings.
            List<String> grammarFileLines = readLinesFromFile("sentence.txt");

            // 2. Create an instance of the GrammarSolver.
            GrammarSolver solver = new GrammarSolver(grammarFileLines);

            // 3. Generate and print 5 random sentences.
            System.out.println("Generating 5 random sentences:");
            String[] sentences = solver.generate("<sentence>", 5);

            for (String sentence : sentences) {
                System.out.println("- " + sentence);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: Could not find the grammar file. Make sure 'sentence.txt' is in the project directory.");
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.err.println("Error processing grammar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Helper method to read all lines from a given file.
     *
     * @param filename The name of the file to read.
     * @return A List of strings, with each string being a line from the file.
     * @throws FileNotFoundException if the file cannot be found.
     */
    private static List<String> readLinesFromFile(String filename) throws FileNotFoundException {
        List<String> lines = new ArrayList<>();
        Scanner fileScanner = new Scanner(new File(filename));
        while (fileScanner.hasNextLine()) {
            lines.add(fileScanner.nextLine());
        }
        fileScanner.close();
        return lines;
    }
}

