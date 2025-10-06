import java.util.Scanner;
public class UniqueCharacters {
    static int getLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } 
        catch (Exception e) {
        }
        return count;
    }
    static char[] uniqueChars(String s) {
        int n = getLength(s);
        char[] result = new char[n];
        int index = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            boolean unique = true;
            for (int j = 0; j < i; j++) {
                if (s.charAt(j) == c) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                result[index++] = c;
            }
        }
        char[] finalArr = new char[index];
        for (int i = 0; i < index; i++) {
            finalArr[i] = result[i];
        }
        return finalArr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] res = uniqueChars(s);
        for (char c : res) {
            System.out.print(c + " ");
        }
    }
}
