import java.util.Scanner;
class ShortestLongest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] words = splitWords(input);
        String[][] wordLengths = getWordLengths(words);
        int[] indices = findShortestLongest(wordLengths);
        System.out.println("Shortest Word: " + wordLengths[indices[0]][0]);
        System.out.println("Longest Word: " + wordLengths[indices[1]][0]);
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
    static int[] findShortestLongest(String[][] wordLengths) {
        int minIndex = 0, maxIndex = 0;
        int min = Integer.parseInt(wordLengths[0][1]);
        int max = min;
        for (int i = 1; i < wordLengths.length; i++) {
            int length = Integer.parseInt(wordLengths[i][1]);
            if (length < min) {
                min = length;
                minIndex = i;
            }
            if (length > max) {
                max = length;
                maxIndex = i;
            }
        }
        return new int[]{minIndex, maxIndex};
    }
}
