import java.util.Scanner;
public class TextProcessor {
    public static String cleanInput(String input) {
        input = input.trim().replaceAll("\\s+", " ");
        String[] words = input.split(" ");
        StringBuilder properCase = new StringBuilder();
        for (String w : words) {
            if (!w.isEmpty()) {
                properCase.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1).toLowerCase()).append(" ");
            }
        }
        return properCase.toString().trim();
    }
    public static void analyzeText(String text) {
        String[] words = text.split("\\s+");
        int wordCount = words.length;
        int sentenceCount = text.split("[.!?]+").length;
        int charCount = text.replaceAll("\\s+", "").length();
        String longestWord = "";
        for (String w : words) {
            String clean = w.replaceAll("[^a-zA-Z]", "");
            if (clean.length() > longestWord.length()) {
                longestWord = clean;
            }
        }
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.replaceAll("\\s+", "").toLowerCase().toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }
        char mostCommonChar = ' ';
        int maxFreq = 0;
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() > maxFreq) {
                mostCommonChar = e.getKey();
                maxFreq = e.getValue();
            }
        }
        System.out.println("\n--- TEXT ANALYSIS ---");
        System.out.println("Word count: " + wordCount);
        System.out.println("Sentence count: " + sentenceCount);
        System.out.println("Character count (no spaces): " + charCount);
        System.out.println("Longest word: " + longestWord);
        System.out.println("Most common character: '" + mostCommonChar + "' (" + maxFreq + " times)");
    }
    public static String[] getWordsSorted(String text) {
        String[] words = text.replaceAll("[^a-zA-Z\\s]", "").split("\\s+");
        Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
        return words;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph of text: ");
        String input = sc.nextLine();
        String cleaned = cleanInput(input);
        System.out.println("\nCleaned Text: " + cleaned);
        analyzeText(cleaned);
        String[] sortedWords = getWordsSorted(cleaned);
        System.out.println("\n--- WORDS IN ALPHABETICAL ORDER ---");
        for (String word : sortedWords) {
            System.out.println(word);
        }
        System.out.print("\nEnter a word to search: ");
        String searchWord = sc.nextLine().trim();
        boolean found = Arrays.stream(sortedWords).anyMatch(w -> w.equalsIgnoreCase(searchWord));
        if (found) {
            System.out.println("The word '" + searchWord + "' is present.");
        } 
        else {
            System.out.println("The word '" + searchWord + "' is not found.");
        }
        scanner.close();
    }
}
