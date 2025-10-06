import java.util.Scanner;
class Length2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] words = splitWords(input);
        String[][] wordLengths = getWordLengths(words);
        System.out.println("Word\tLength");
        for (String[] wl : wordLengths) {
            System.out.println(wl[0] + "\t" + Integer.parseInt(wl[1]));
        }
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
    static String[][] getWordLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(words[i].length());
        }
        return result;
    }
}
