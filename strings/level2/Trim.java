import java.util.Scanner;
class Trim {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str = input.nextLine();
        String trimmed = customTrim(str); 
        String builtInTrimmed = str.trim();
        boolean isEqual = compareStrings(trimmed, builtInTrimmed);
        System.out.println("Custom Trimmed: '" + trimmed + "'");
        System.out.println("Built-in Trimmed: '" + builtInTrimmed + "'");
        System.out.println("Are both trims equal? " + isEqual);
    }
    static String customTrim(String s) {
        int start = 0, end = 0;
        int length = 0;
        for (int i = 0;; i++) {
            try {
                s.charAt(i);
                length++;
            } 
			catch (Exception e) {
                break;
            }
        }
        for (int i = 0; i < length; i++) {
            if (s.charAt(i) != ' ') {
                start = i;
                break;
            }
        }
        for (int i = length - 1; i >= 0; i--) {
            if (s.charAt(i) != ' ') {
                end = i;
                break;
            }
        }
        return substring(s, start, end + 1);
    }
    static String substring(String s, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result += s.charAt(i);
        }
        return result;
    }
    static boolean compareStrings(String s1, String s2) {
        int len1 = 0, len2 = 0;
        for (int i = 0;; i++) {
            try {
                s1.charAt(i);
                len1++;
            } 
			catch (Exception e) {
                break;
            }
        }
        for (int i = 0;; i++) {
            try {
                s2.charAt(i);
                len2++;
            } 
			catch (Exception e) {
                break;
            }
        }
        if (len1 != len2) {
			return false;
		}
        for (int i = 0; i < len1; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
				return false;
			}
        }
        return true;
    }
}
