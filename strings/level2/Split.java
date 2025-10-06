import java.util.Scanner;
class Split {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] customWords = splitWords(input);
        String[] builtInWords = input.split(" ");
        boolean areEqual = compareArrays(customWords, builtInWords);
        System.out.println("Custom Split:");
        for (String word : customWords) {
            System.out.println(word);
        }
        System.out.println("Built-in Split:");
        for (String word : builtInWords) {
            System.out.println(word);
        }
        System.out.println("Are both splits equal? " + areEqual);
    }
    static String[] splitWords(String s) {
        int wordCount = 1;
        for (int i = 0;; i++) {
            try {
                if (s.charAt(i) == ' ') {
                    wordCount++;
                }
            } 
			catch (Exception e) {
                break;
            }
        }
        String[] words = new String[wordCount];
        int start = 0;
        int index = 0;
        for (int i = 0;; i++) {
            try {
                if (s.charAt(i) == ' ') {
                    words[index++] = s.substring(start, i);
                    start = i + 1;
                }
            } 
			catch (Exception e) {
                words[index] = s.substring(start);
                break;
            }
        }
        return words;
    }
    static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) {
			return false;
		}
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) {
				return false;
			}
        }
        return true;
    }
}
