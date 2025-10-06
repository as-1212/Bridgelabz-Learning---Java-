import java.util.Scanner;
class IllegalArgument {
    public static void generateIllegalArgumentException(String str, int start, int end) {
        str.substring(start, end); 
    }
    public static void main(String[] args) {
        String str = "Hello";
        try {
            generateIllegalArgumentException(str, 5, 2);
        } 
		catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException caught!");
        }
    }
}
