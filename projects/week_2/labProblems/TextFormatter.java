import java.util.Scanner;
public class TextFormatter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = sc.nextLine();
        System.out.println("Enter line width:");
        int width = sc.nextInt();
        String[] words = splitWords(text);
        List<String> justified = justifyText(words, width);
        List<String> centered = centerText(words, width);
        System.out.println("\nJustified Text:");
        printWithNumbers(justified);

        System.out.println("\nCentered Text:");
        printWithNumbers(centered);
    }
    public static String[] splitWords(String text) {
        return text.trim().split("\\s+"); // simplification
    }
    public static List<String> justifyText(String[] words, int width) {
        List<String> lines = new ArrayList<>();
        int i = 0;
        while (i < words.length) {
            int len = words[i].length();
            int j = i + 1;
            while (j < words.length && len + 1 + words[j].length() <= width) {
                len += 1 + words[j].length();
                j++;
            }
            StringBuilder sb = new StringBuilder();
            int gaps = j - i - 1;
            if (j == words.length || gaps == 0) {
                for (int k = i; k < j; k++) {
sb.append(words[k]).append(" ");
	}
                sb.deleteCharAt(sb.length() - 1);
                while (sb.length() < width) {
sb.append(" ");
	}
            } 
else {
                int totalSpaces = width - (len - gaps);
                int space = totalSpaces / gaps;
                int extra = totalSpaces % gaps;
                for (int k = i; k < j - 1; k++) {
                    sb.append(words[k]);
                    for (int s = 0; s < space; s++) sb.append(" ");
                    if (extra-- > 0) sb.append(" ");
                }
                sb.append(words[j - 1]);
            }
            lines.add(sb.toString());
            i = j;
        }
        return lines;
    }
    public static List<String> centerText(String[] words, int width) {
        List<String> lines = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (sb.length() + w.length() + 1 > width) {
                lines.add(centerLine(sb.toString().trim(), width));
                sb = new StringBuilder();
            }
            sb.append(w).append(" ");
        }
        if (sb.length() > 0) {
lines.add(centerLine(sb.toString().trim(), width));
}
        return lines;
    }

    public static String centerLine(String line, int width) {
        int padding = (width - line.length()) / 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padding; i++) {
sb.append(" ");
	}
        sb.append(line);
        while (sb.length() < width) {
sb.append(" ");
}
        return sb.toString();
    }

    public static void printWithNumbers(List<String> lines) {
        int i = 1;
        for (String line : lines) {
            System.out.printf("%2d | %-30s | (%d chars)\n", i++, line, line.length());
        }
    }
}

