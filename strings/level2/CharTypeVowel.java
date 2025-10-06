import java.util.Scanner;
class CharTypeVowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String input = sc.nextLine();       
        String[][] result = getCharacterTypes(input);
        System.out.println("Character\tType");
        for (String[] pair : result) {
            System.out.println(pair[0] + "\t\t" + pair[1]);
        }
    }
    static String[][] getCharacterTypes(String s) {
        int length = 0;
        for (int i = 0;; i++) {
            try {
                s.charAt(i);
                length++;
            } 
			catch (Exception e) {
                break;
            }
        }
        String[][] result = new String[length][2];
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            result[i][0] = String.valueOf(c);
            if (Character.isLetter(c)) {
                char lower = Character.toLowerCase(c);
                if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                    result[i][1] = "Vowel";
                } 
				else {
                    result[i][1] = "Consonant";
                }
            } 
			else {
                result[i][1] = "Not a Letter";
            }
        }
        return result;
    }
}
