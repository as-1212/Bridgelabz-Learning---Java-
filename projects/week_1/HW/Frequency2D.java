import java.util.Scanner;
public class Frequency2D {
    static String[][] charFrequency(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        String[][] result = new String[s.length()][2];
        int index = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (freq[c] != 0) {
                result[index][0] = String.valueOf(c);
                result[index][1] = String.valueOf(freq[c]);
                freq[c] = 0;
                index++;
            }
        }
        String[][] finalArr = new String[index][2];
        for (int i = 0; i < index; i++) {
            finalArr[i] = result[i];
	    }
        return finalArr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[][] res = charFrequency(s);
        for (String[] r : res) {
            System.out.println(r[0] + " - " + r[1]);
        }
    }
}
