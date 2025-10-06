import java.util.Scanner;
public class ShortestLongest {
    static int getLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (Exception e) {
        }
        return count;
    }
    static String[] splitWords(String s) {
        int n = getLength(s);
        int spaceCount = 1;
        for (int i = 0; i < n; i++) {
if (s.charAt(i) == ' ') {
spaceCount++;
}
}
        String[] words = new String[spaceCount];
        int start = 0, index = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == ' ') {
                words[index++] = s.substring(start, i);
                start = i + 1;
            }
        }
        words[index] = s.substring(start);
        return words;
    }
    static String[][] wordLength(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(getLength(words[i]));
        }
        return result;
    }
    static int[] findMinMax(String[][] arr) {
        int min = Integer.parseInt(arr[0][1]), max = min;
        int minIndex = 0, maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            int len = Integer.parseInt(arr[i][1]);
            if (len < min) {
                min = len;
                minIndex = i;
            }
            if (len > max) {
                max = len;
                maxIndex = i;
            }
        }
        return new int[]{minIndex, maxIndex};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] words = splitWords(s);
        String[][] res = wordLength(words);
        int[] minmax = findMinMax(res);
        System.out.println("Shortest: " + res[minmax[0]][0]);
        System.out.println("Longest: " + res[minmax[1]][0]);
    }
}

