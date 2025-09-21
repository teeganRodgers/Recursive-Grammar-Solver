import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * The GrammarSolver class can generate random instances of a grammar.
 * It reads a grammar from a list of strings and uses a map to store the
 * non-terminal symbols and their corresponding rules. The core logic uses
 * recursion to expand non-terminals into a sequence of terminals.
 */
public class GrammarSolver {

    // A map to store the grammar rules.
    // The key is the non-terminal symbol (e.g., "<sentence>").
    // The value is an array of rules, where each rule is a string of terminals
    // and/or non-terminals.
    private final Map<String, String[]> grammarRules;

    /**
     * Constructs a new GrammarSolver. It processes a list of strings representing
     * the grammar rules and stores them in a map for efficient lookup.
     *
     * @param rules A List of strings, where each string is a BNF grammar rule.
     * @throws IllegalArgumentException if the list is null, empty, or if there are
     *                                  duplicate non-terminals.
     */
    public GrammarSolver(List<String> rules) {
        if (rules == null || rules.isEmpty()) {
            throw new IllegalArgumentException("Grammar rules cannot be null or empty.");
        }

        this.grammarRules = new HashMap<>();

        for (String rule : rules) {
            // Split the rule into the non-terminal and its definitions
            String[] parts = rule.split("::=");
            String nonTerminal = parts[0].trim();

            if (this.grammarRules.containsKey(nonTerminal)) {
                throw new IllegalArgumentException("Duplicate non-terminal found: " + nonTerminal);
            }

            // Split the definitions by the '|' delimiter
            String[] definitions = parts[1].split("\\|");

            // Trim whitespace from each definition
            for (int i = 0; i < definitions.length; i++) {
                definitions[i] = definitions[i].trim();
            }

            this.grammarRules.put(nonTerminal, definitions);
        }
    }

    /**
     * Checks if a given symbol is a non-terminal in the grammar.
     *
     * @param symbol The symbol to check.
     * @return true if the symbol is a non-terminal, false otherwise.
     */
    public boolean isNonTerminal(String symbol) {
        return grammarRules.containsKey(symbol);
    }

    /**
     * Generates a specified number of random instances of a given symbol.
     *
     * @param symbol The non-terminal symbol to generate (e.g., "<sentence>").
     * @param times  The number of instances to generate.
     * @return An array of strings, where each string is a randomly generated instance.
     * @throws IllegalArgumentException if the symbol is not a non-terminal in the grammar.
     */
    public String[] generate(String symbol, int times) {
        if (!isNonTerminal(symbol)) {
            throw new IllegalArgumentException("Symbol is not a non-terminal in this grammar: " + symbol);
        }
        if (times < 0) {
            throw new IllegalArgumentException("Number of times cannot be negative.");
        }

        String[] results = new String[times];
        for (int i = 0; i < times; i++) {
            results[i] = generateRecursive(symbol).trim();
        }
        return results;
    }

    /**
     * The core recursive helper method that generates a single random instance
     * for a given symbol.
     *
     * @param symbol The symbol to expand.
     * @return A randomly generated string for the given symbol.
     */
    private String generateRecursive(String symbol) {
        // Base case: If the symbol is a terminal, just return it.
        if (!isNonTerminal(symbol)) {
            return symbol + " ";
        }

        // Recursive step:
        // 1. Get the rules for the non-terminal symbol.
        String[] rules = grammarRules.get(symbol);

        // 2. Choose one rule at random.
        Random rand = new Random();
        String randomRule = rules[rand.nextInt(rules.length)];

        // 3. Split the chosen rule into its component parts.
        String[] parts = randomRule.split("\\s+"); // Split by one or more spaces

        // 4. Recursively generate text for each part of the rule.
        StringBuilder result = new StringBuilder();
        for (String part : parts) {
            result.append(generateRecursive(part));
        }

        return result.toString();
    }
}


