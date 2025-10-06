import java.util.Scanner;
class Uppercase {
    public static String convertToUpperCase(String str) {
        StringBuilder upperCaseStr = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'a' && c <= 'z') {
                c = (char) (c - 32); 
            }
            upperCaseStr.append(c);
        }
        return upperCaseStr.toString();
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter text to convert to uppercase:");
        String text = input.next();
        String upperCaseCustom = convertToUpperCase(text);
        String upperCaseBuiltIn = text.toUpperCase();
        System.out.println("Uppercase using charAt(): " + upperCaseCustom);
        System.out.println("Uppercase using built-in toUpperCase(): " + upperCaseBuiltIn);
        System.out.println("Do the uppercase texts match? " + upperCaseCustom.equals(upperCaseBuiltIn));
    }
}
