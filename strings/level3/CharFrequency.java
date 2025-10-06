import java.util.Scanner;
class CharFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        String[][] result = getFrequencies(text);
        for (String[] row : result) {
            if (row[0] != null) {
                System.out.println(row[0] + " : " + row[1]);
			}
        }
    }
    public static String[][] getFrequencies(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        String[][] result = new String[s.length()][2];
        int index = 0;
        boolean[] visited = new boolean[256];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!visited[c]) {
                result[index][0] = Character.toString(c);
                result[index][1] = Integer.toString(freq[c]);
                visited[c] = true;
                index++;
            }
        }
        return result;
    }
}
