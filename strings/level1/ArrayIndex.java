import java.util.Scanner;
class ArrayIndex {
    public static void generateArrayIndexOutOfBoundsException(String[] arr) {
        String element = arr[arr.length]; 
    }
    public static void main(String[] args) {
        String[] arr = {"Alice", "Bob"};
        try {
            generateArrayIndexOutOfBoundsException(arr);
        } 
		catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught!");
        }
    }
}
