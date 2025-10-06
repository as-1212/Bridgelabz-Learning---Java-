import java.util.Scanner;
class NullPointer {
    public static void generateNullPointerException() {
        String text = null;
        text.charAt(0); 
    }
    public static void main(String[] args) {
        try {
            generateNullPointerException();
        } 
		catch (NullPointerException e) {
            System.out.println("NullPointerException caught!");
        }
    }
}
