import java.util.Scanner;
class AnagramChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String a = input.nextLine();
        String b = input.nextLine();
        System.out.println(areAnagrams(a, b));
    }
    public static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) {
			return false;
		}
        int[] freq1 = new int[256];
        int[] freq2 = new int[256];
        for (int i = 0; i < a.length(); i++) {
            freq1[a.charAt(i)]++;
            freq2[b.charAt(i)]++;
        }
        for (int i = 0; i < 256; i++) {
            if (freq1[i] != freq2[i]) {
				return false;
			}
        }
        return true;
    }
}
