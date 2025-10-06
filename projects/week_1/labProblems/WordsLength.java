import java.util.Scanner;
public class WordsLength {
    static int getLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (Exception e) {
        }
        return count;
    }
    static String[] splitWords(String s) {
        int n = getLength(s);
        int spaceCount = 1;
        for (int i = 0; i < n; i++) {
if (s.charAt(i) == ' ') {
spaceCount++;
}
}
        String[] words = new String[spaceCount];
        int start = 0, index = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == ' ') {
                words[index++] = s.substring(start, i);
                start = i + 1;
            }
        }
        words[index] = s.substring(start);
        return words;
    }
    static String[][] wordLength(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(getLength(words[i]));
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] words = splitWords(s);
        String[][] res = wordLength(words);
        System.out.println("Word\tLength");
        for (String[] row : res) {
System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
}
    }
}
