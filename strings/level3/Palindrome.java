import java.util.Scanner;
class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        System.out.println(isPalindrome(text));
        System.out.println(isPalindromeRecursive(text, 0, text.length() - 1));
        System.out.println(isPalindromeArray(text));
    }
    public static boolean isPalindrome(String s) {
        int start = 0, end = s.length() - 1;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
				return false;
			}
            start++;
            end--;
        }
        return true;
    }
    public static boolean isPalindromeRecursive(String s, int start, int end) {
        if (start >= end) {
			return true;
		}
        if (s.charAt(start) != s.charAt(end)) {
			return false;
		}
        return isPalindromeRecursive(s, start + 1, end - 1);
    }
    public static boolean isPalindromeArray(String s) {
        char[] original = s.toCharArray();
        char[] reversed = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            reversed[i] = s.charAt(s.length() - 1 - i);
        }
        for (int i = 0; i < s.length(); i++) {
            if (original[i] != reversed[i]) {
				return false;
			}
        }
        return true;
    }
}
