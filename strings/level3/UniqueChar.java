import java.util.Scanner;
class UniqueChar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        char[] unique = findUniqueCharacters(text);
        for (char c : unique) {
            if (c != 0) {
				System.out.print(c + " ");
			}
        }
    }
    public static int getLength(String s) {
        int len = 0;
        try {
            while (true) {
                s.charAt(len);
                len++;
            }
        } 
		catch (Exception e) {
        }
        return len;
    }
    public static char[] findUniqueCharacters(String s) {
        int len = getLength(s);
        char[] result = new char[len];
        int index = 0;
        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            boolean isUnique = true;
            for (int j = 0; j < i; j++) {
                if (s.charAt(j) == ch) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                result[index++] = ch;
            }
        }
        return result;
    }
}
