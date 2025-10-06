import java.util.Scanner;
public class CaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = sc.nextLine();
        String upper = toUpperCaseManual(text);
        String lower = toLowerCaseManual(text);
        String title = toTitleCaseManual(text);
        System.out.println("\nCase Conversion Results:");
        System.out.printf("%-15s %-30s\n", "Conversion", "Result");
        System.out.printf("%-15s %-30s\n", "Uppercase", upper);
        System.out.printf("%-15s %-30s\n", "Lowercase", lower);
        System.out.printf("%-15s %-30s\n", "Title Case", title);
    }
    public static String toUpperCaseManual(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                sb.append((char) (c - 32));
            }
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    public static String toLowerCaseManual(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                sb.append((char) (c + 32));
            }
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    public static String toTitleCaseManual(String text) {
        String lower = toLowerCaseManual(text);
        StringBuilder sb = new StringBuilder();
        boolean capitalize = true;
        for (char c : lower.toCharArray()) {
            if (c == ' ') {
                sb.append(c);
                capitalize = true;
            } 
            else if (capitalize && c >= 'a' && c <= 'z') {
                sb.append((char) (c - 32));
                capitalize = false;
            } 
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
