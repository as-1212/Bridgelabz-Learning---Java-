import java.util.Scanner;
class FrequencyUnique {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        char[] unique = getUnique(text);
        String[][] freq = getFrequency(text, unique);
        for (String[] row : freq) {
            if (row[0] != null)
                System.out.println(row[0] + " : " + row[1]);
        }
    }
    public static char[] getUnique(String s) {
        char[] result = new char[s.length()];
        int index = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            boolean found = false;
            for (int j = 0; j < index; j++) {
                if (result[j] == ch) {
                    found = true;
                    break;
                }
            }
            if (!found) {
				result[index++] = ch;
			}
        }
        return result;
    }
    public static String[][] getFrequency(String s, char[] unique) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        String[][] result = new String[unique.length][2];
        for (int i = 0; i < unique.length; i++) {
            if (unique[i] != 0) {
                result[i][0] = Character.toString(unique[i]);
                result[i][1] = Integer.toString(freq[unique[i]]);
            }
        }
        return result;
    }
}
