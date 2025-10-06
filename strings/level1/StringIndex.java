import java.util.Scanner;
class StringIndex {
    public static void generateStringIndexOutOfBoundsException(String str) {
        char c = str.charAt(str.length());
    }
    public static void main(String[] args) {
        String str = "Hello";
        try {
            generateStringIndexOutOfBoundsException(str);
        } 
		catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException caught!");
        }
    }
}
