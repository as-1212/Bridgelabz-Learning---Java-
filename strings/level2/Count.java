import java.util.Scanner;
class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        int[] counts = countVowelsConsonants(input);
        System.out.println("Vowels: " + counts[0]);
        System.out.println("Consonants: " + counts[1]);
    }
    static int[] countVowelsConsonants(String s) {
        int vowels = 0, consonants = 0;
        for (int i = 0;; i++) {
            try {
                char c = s.charAt(i);
                if (Character.isLetter(c)) {
                    c = Character.toLowerCase(c);
                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                        vowels++;
                    } 
					else {
                        consonants++;
                    }
                }
            } 
			catch (Exception e) {
                break;
            }
        }
        return new int[]{vowels, consonants};
    }
}
