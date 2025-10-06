import java.util.Scanner;
class Lowercase {
    public static String convertToLowerCase(String str) {
        StringBuilder lowerCaseStr = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + 32); 
            }
            lowerCaseStr.append(c);
        }
        return lowerCaseStr.toString();
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter text to convert to lowercase:");
        String text = input.next();
        String lowerCaseCustom = convertToLowerCase(text);
        String lowerCaseBuiltIn = text.toLowerCase();
        System.out.println("Lowercase using charAt(): " + lowerCaseCustom);
        System.out.println("Lowercase using built-in toLowerCase(): " + lowerCaseBuiltIn);
        System.out.println("Do the lowercase texts match? " + lowerCaseCustom.equals(lowerCaseBuiltIn));
    }
}
