import java.util.Scanner;
class Frequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        String[] result = getFrequencies(text);
        for (String res : result) {
            if (res != null) {
                System.out.println(res);
			}
        }
    }
    public static String[] getFrequencies(String s) {
        char[] chars = s.toCharArray();
        int[] freq = new int[chars.length];
        String[] result = new String[chars.length];
        for (int i = 0; i < chars.length; i++) {
            freq[i] = 1;
            if (chars[i] == '0') {
				continue;
			}
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0';
                }
            }
        }
        int index = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                result[index++] = chars[i] + " : " + freq[i];
            }
        }
        return result;
    }
}
