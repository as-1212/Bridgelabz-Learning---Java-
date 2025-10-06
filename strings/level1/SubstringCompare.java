import java.util.Scanner;
class SubstringCompare {
    public static String createSubstringUsingCharAt(String str, int start, int end) {
        StringBuilder substring = new StringBuilder();
        for (int i = start; i < end; i++) {
            substring.append(str.charAt(i));
        }
        return substring.toString();
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string to extract a substring:");
        String str = input.next();
        System.out.println("Enter start index:");
        int start = input.nextInt();
        System.out.println("Enter end index:");
        int end = input.nextInt();
        String substringCharAt = createSubstringUsingCharAt(str, start, end);
        String substringBuiltIn = str.substring(start, end);
        System.out.println("Substring using charAt(): " + substringCharAt);
        System.out.println("Substring using built-in substring(): " + substringBuiltIn);
        System.out.println("Do the substrings match? " + substringCharAt.equals(substringBuiltIn));
    }
}
