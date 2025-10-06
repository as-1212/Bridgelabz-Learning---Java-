import java.util.Scanner;
class ArrayCompare {
    public static char[] stringToCharArray(String str) {
        char[] charArray = new char[str.length()];
        for (int i = 0; i < str.length(); i++) {
            charArray[i] = str.charAt(i);
        }
        return charArray;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = input.next();
        char[] charArrayCustom = stringToCharArray(str);
        char[] charArrayBuiltIn = str.toCharArray();
        System.out.println("Are the char arrays equal? " + java.util.Arrays.equals(charArrayCustom, charArrayBuiltIn));
    }
}
