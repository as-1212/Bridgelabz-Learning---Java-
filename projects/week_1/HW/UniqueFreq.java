import java.util.Scanner;
public class UniqueFreq {
    static char[] uniqueChars(String s) {
        char[] arr = new char[s.length()];
        int index = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean unique = true;
            for (int j = 0; j < i; j++) {
                if (s.charAt(j) == c) {
                    unique = false;
                }
            if (unique) {
                arr[index++] = c;
            }
        }
        char[] finalArr = new char[index];
        for (int i = 0; i < index; i++) {
            finalArr[i] = arr[i];
	    }
        return finalArr;
    }
    static String[][] frequency(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
}
        char[] uniq = uniqueChars(s);
        String[][] res = new String[uniq.length][2];
        for (int i = 0; i < uniq.length; i++) {
            res[i][0] = String.valueOf(uniq[i]);
            res[i][1] = String.valueOf(freq[uniq[i]]);
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[][] res = frequency(s);
        for (String[] r : res) {
            System.out.println(r[0] + " - " + r[1]);
        }
    }
}
