import java.util.Scanner;
class Compare {
    public static boolean compareStringsUsingCharAt(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first string:");
        String str1 = input.next();
        System.out.println("Enter second string:");
        String str2 = input.next();
        boolean areEqualCharAt = compareStringsUsingCharAt(str1, str2);
        boolean areEqualBuiltIn = str1.equals(str2);
        System.out.println("Are the two strings equal using charAt()? " + areEqualCharAt);
        System.out.println("Are the two strings equal using equals()? " + areEqualBuiltIn);
    }
}
