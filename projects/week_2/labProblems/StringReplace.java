import java.util.Scanner;
public class StringReplace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter main text:");
        String text = sc.nextLine();
        System.out.println("Enter substring to find:");
        String find = sc.nextLine();
        System.out.println("Enter replacement substring:");
        String replace = sc.nextLine();
        String manualResult = manualReplace(text, find, replace);
        String builtInResult = text.replace(find, replace);
        boolean same = compareWithBuiltIn(manualResult, builtInResult);
        System.out.println("\nOriginal: " + text);
        System.out.println("Manual Replace: " + manualResult);
        System.out.println("Built-in Replace: " + builtInResult);
        System.out.println("Comparison: " + (same ? "MATCH" : "MISMATCH"));
    }
    public static String manualReplace(String text, String find, String replace) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            if (i + find.length() <= text.length() &&
                text.substring(i, i + find.length()).equals(find)) {
                result.append(replace);
                i += find.length();
            } 
            else {
                result.append(text.charAt(i));
                i++;
            }
        }
        return result.toString();
    }
    public static boolean compareWithBuiltIn(String manual, String builtIn) {
        return manual.equals(builtIn);
    }
}
