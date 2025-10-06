import java.util.*;

public class StringUtilityApp {
    private static StringBuilder output = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        performTextAnalysis("Java is fun. Java is powerful!");
        System.out.println(performTransformations("hello java", new String[]{"upper", "reverse"}));
        performASCIIOperations("ABCxyz");
        performPerformanceTest(1000);
        performComparisonAnalysis(new String[]{"Java", "java"});
        performCustomAlgorithms("madam");
        displayResults();
        sc.close();
    }

    public static void performTextAnalysis(String text) {
        output.append("Length: ").append(text.length()).append("\n");
        String[] words = text.split("\\s+");
        output.append("Words: ").append(words.length).append("\n");
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) freq.put(c, freq.getOrDefault(c, 0) + 1);
        output.append("Char Frequency: ").append(freq).append("\n");
    }

    public static String performTransformations(String text, String[] ops) {
        StringBuilder sb = new StringBuilder(text);
        for (String op : ops) {
            if (op.equals("upper")) sb = new StringBuilder(sb.toString().toUpperCase());
            if (op.equals("lower")) sb = new StringBuilder(sb.toString().toLowerCase());
            if (op.equals("reverse")) sb.reverse();
        }
        return sb.toString();
    }

    public static void performASCIIOperations(String text) {
        for (char c : text.toCharArray()) output.append(c).append(":").append((int) c).append("\n");
    }

    public static void performPerformanceTest(int iterations) {
        long start = System.nanoTime();
        String s = "";
        for (int i = 0; i < iterations; i++) s += i;
        long end = System.nanoTime();
        output.append("String time: ").append(end - start).append("\n");
        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) sb.append(i);
        end = System.nanoTime();
        output.append("StringBuilder time: ").append(end - start).append("\n");
    }

    public static void performComparisonAnalysis(String[] strings) {
        output.append(strings[0].equals(strings[1])).append("\n");
        output.append(strings[0].compareTo(strings[1])).append("\n");
    }

    public static void performCustomAlgorithms(String text) {
        String reversed = new StringBuilder(text).reverse().toString();
        output.append("Palindrome: ").append(text.equals(reversed)).append("\n");
    }

    public static void displayResults() {
        System.out.println(output.toString());
    }
}
