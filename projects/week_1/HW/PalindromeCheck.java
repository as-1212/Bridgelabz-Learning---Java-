import java.util.Scanner;
public class PalindromeCheck {
    static boolean isPalindrome1(String s) {
        int start = 0, end = s.length() - 1;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++; end--;
        }
        return true;
    }
    static boolean isPalindrome2(String s, int start, int end) {
        if (start >= end) {
            return true;
	    }
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }
        return isPalindrome2(s, start + 1, end - 1);
    }
    static boolean isPalindrome3(String s) {
        char[] orig = s.toCharArray();
        char[] rev = reverse(s);
        for (int i = 0; i < orig.length; i++) {
            if (orig[i] != rev[i]) {
                return false;
            }
        return true;
	    }
    }
    static char[] reverse(String s) {
        char[] arr = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(s.length() - 1 - i);
            return arr;
	    }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(isPalindrome1(s));
        System.out.println(isPalindrome2(s, 0, s.length() - 1));
        System.out.println(isPalindrome3(s));
    }
}
