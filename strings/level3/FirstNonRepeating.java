import java.util.Scanner;
class FirstNonRepeating {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        char result = findFirstNonRepeating(text);
        System.out.println(result);
    }
    public static char findFirstNonRepeating(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
				return s.charAt(i);
			}
        }
        return 0;
    }
}
