import java.util.Scanner;
class NumberFormat {
    public static void generateNumberFormatException(String str) {
        Integer.parseInt(str); 
    }
    public static void main(String[] args) {
        String str = "abc";
        try {
            generateNumberFormatException(str);
        } 
		catch (NumberFormatException e) {
            System.out.println("NumberFormatException caught!");
        }
    }
}
