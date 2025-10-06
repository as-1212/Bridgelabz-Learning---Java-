import java.util.Scanner;
public class StringLength {
    static int Len(String s) {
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
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string:");
        String s = sc.nextLine();
        System.out.println("length is: " + Len(s));
        System.out.println("built-in length is: " + s.length());
    }
}
