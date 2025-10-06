import java.util.Scanner;
public class SpellChecker {
    static String[] extractWords(String sentence) {
        String[] temp = new String[100];
        int count = 0, start = 0;
        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            if (c == ' ' || c == '.' || c == ',' || c == '!' || c == '?') {
                if (start < i) {
                    temp[count++] = sentence.substring(start, i);
                }
                start = i + 1;
            }
        }
        if (start < sentence.length()) {
            temp[count++] = sentence.substring(start);
        }
        String[] words = new String[count];
        System.arraycopy(temp, 0, words, 0, count);
        return words;
    }
    static int stringDistance(String a, String b) {
        int n = a.length(), m = b.length();
        int[][] dp = new int[n+1][m+1];
        for (int i=0;i<=n;i++) {
            dp[i][0]=i;
        }
        for (int j=0;j<=m;j++) {
            dp[0][j]=j;
        }
        for (int i=1;i<=n;i++) {
            for (int j=1;j<=m;j++) {
                if (a.charAt(i-1)==b.charAt(j-1)) {
                    dp[i][j]=dp[i-1][j-1];
	            }
                else {
                    dp[i][j]=1+Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i][j-1]));
	        }
            return dp[n][m];
        }
    }
    static String findClosest(String word, String[] dict) {
        String best = word;
        int min = Integer.MAX_VALUE;
        for (String d : dict) {
            int dist = stringDistance(word.toLowerCase(), d.toLowerCase());
            if (dist < min) {
                min = dist;
                best = d;
            }
        }
        if (min<=2) {
            return best;
        }
        return word;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter dictionary words (space separated):");
        String[] dict = extractWords(sc.nextLine());
        System.out.println("Enter sentence:");
        String[] words = extractWords(sc.nextLine());
        System.out.printf("%-15s %-15s %-10s %-10s\n","Word","Suggestion","Distance","Status");
        for (String w:words) {
            String s = findClosest(w,dict);
            int d = stringDistance(w,s);
            String status = (d==0)?"Correct":"Misspelled";
            System.out.printf("%-15s %-15s %-10d %-10s\n",w,s,d,status);
        }
    }
}

