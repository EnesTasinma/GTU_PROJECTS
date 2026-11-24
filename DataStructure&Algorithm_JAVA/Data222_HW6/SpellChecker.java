import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

// SpellChecker class to check spelling and provide suggestions.
public class SpellChecker {
    // Name of the file containing the dictionary words.
    private static final String DICTIONARY_FILE = "dictionary.txt";
    // HashSet to store the dictionary words.
    private GTUHashSet<String> dictionary;

    // Constructor to initialize the spell checker and load the dictionary.
    public SpellChecker() throws IOException {
        dictionary = new GTUHashSet<>();
        loadDictionary();
    }

    // Loads the dictionary words from the file into the hash set.
    private void loadDictionary() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(DICTIONARY_FILE));
        String word;
        // Read each line from the dictionary file.
        while ((word = reader.readLine()) != null) {
            // Add each word to the dictionary in lowercase.
            dictionary.add(word.trim().toLowerCase());
        }
        reader.close();
        // Print the total number of words loaded.
        System.out.println("Dictionary loaded with " + dictionary.size() + " words.");
    }

    // Generates all possible words with an edit distance of 1 from the given word.
    private GTUHashSet<String> generateEditDistance1(String word) {
        GTUHashSet<String> edits = new GTUHashSet<>();
        int len = word.length();
        int minLen = Math.max(2, len - 2);
        int maxLen = len + 2;

        // Deletion (length decreases by 1)
        if (len > minLen) {
            for (int i = 0; i < len; i++) {
                String deletion = word.substring(0, i) + word.substring(i + 1);
                edits.add(deletion);
            }
        }

        // Insertion (length increases by 1)
        if (len < maxLen) {
            for (int i = 0; i <= len; i++) {
                for (char c = 'a'; c <= 'z'; c++) {
                    String insertion = word.substring(0, i) + c + word.substring(i);
                    edits.add(insertion);
                }
            }
        }

        // Substitution (length stays the same)
        for (int i = 0; i < len; i++) {
            for (char c = 'a'; c <= 'z'; c++) {
                // Avoid substituting a letter with itself.
                if (c != word.charAt(i)) {
                    String substitution = word.substring(0, i) + c + word.substring(i + 1);
                    edits.add(substitution);
                }
            }
        }

        // Return the set of all generated edits.
        return edits;
    }


    // Generates all possible words with an edit distance of 2 from the given word.
    private GTUHashSet<String> generateEditDistance2(String word) {
        GTUHashSet<String> edits2 = new GTUHashSet<>();
        int minLen = Math.max(2, word.length() - 2);
        int maxLen = word.length() + 2;

        // Use custom iterator for generating distance-2 edits.
        GTUHashSet<String> edits1 = generateEditDistance1(word);
        GTUHashSet.GTUHashSetIterator<String> it1 = edits1.iterator();

        while (it1.hasNext()) {
            String edit1 = it1.next();
            GTUHashSet<String> secondLevelEdits = generateEditDistance1(edit1);
            GTUHashSet.GTUHashSetIterator<String> it2 = secondLevelEdits.iterator();

            while (it2.hasNext()) {
                String edit2 = it2.next();
                if (edit2.length() >= minLen && edit2.length() <= maxLen) {
                    edits2.add(edit2);
                }
            }
        }

        // Return the set of all generated distance 2 edits.
        return edits2;
    }


    // Starts the spell checking process for a given input word.
    public void start(String input) {
        long startTime = System.nanoTime();

        GTUHashSet<String> suggestions = new GTUHashSet<>();
        int minLen = Math.max(2, input.length() - 2);
        int maxLen = input.length() + 2;

        // Generate edit distance 1 suggestions.
        GTUHashSet<String> editDistance1 = generateEditDistance1(input);
        GTUHashSet.GTUHashSetIterator<String> iter1 = editDistance1.iterator();
        while (iter1.hasNext()) {
            String variant = iter1.next();
            if (dictionary.contains(variant) && variant.length() >= minLen && variant.length() <= maxLen) {
                suggestions.add(variant);
            }
        }

        // Generate edit distance 2 suggestions.
        iter1 = editDistance1.iterator(); // Reuse the iterator for the first distance.
        while (iter1.hasNext()) {
            String variant1 = iter1.next();
            GTUHashSet<String> editDistance2 = generateEditDistance1(variant1);
            GTUHashSet.GTUHashSetIterator<String> iter2 = editDistance2.iterator();
            while (iter2.hasNext()) {
                String variant2 = iter2.next();
                if (dictionary.contains(variant2) && variant2.length() >= minLen && variant2.length() <= maxLen) {
                    suggestions.add(variant2);
                }
            }
        }

        // Print the collected suggestions.
        if (suggestions.isEmpty()) {
            System.out.println("No suggestions found.");
        } else {
            System.out.println(suggestions);
        }

        long endTime = System.nanoTime();
        // Print the time taken for lookup and suggestion generation.
        System.out.printf("Lookup and suggestion took %.2f ms\n", (endTime - startTime) / 1e6);
    }


    // Returns the loaded dictionary for external access.
    public GTUHashSet<String> getDict() {
        return this.dictionary;
    }

    // Main method to run the spell checker in interactive mode.
    public static void main(String[] args) throws IOException {
        SpellChecker spellChecker = new SpellChecker();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            // Prompt the user for input.
            System.out.print("\nEnter a word to check (or type 'quitnow' to quit): ");
            String input = reader.readLine().trim().toLowerCase();

            // Exit the program if the user types the exit command.
            if (input.equals("quitnow")) {
                System.out.println("Exiting...");
                break;
            }

            // Check if the word is in the dictionary.
            if (spellChecker.getDict().contains(input)) {
                System.out.println("✅ Correct.");
            } else {
                System.out.println("❌ Incorrect.");
                System.out.print("Suggestions: ");
                
                // Generate and print suggestions for the incorrect word.
                spellChecker.start(input);

                // Print dictionary stats.
                spellChecker.getDict().printStats();
            }
        }

        reader.close();
    }
}
