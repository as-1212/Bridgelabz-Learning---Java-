import java.util.Scanner;
class DigitsReverse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);        
        // Input the number
        System.out.println("Enter a number: ");
        int num = input.nextInt();
        int count = 0;
        int tempNum = num; 
        while (tempNum != 0) {
            tempNum /= 10;  
            count++;  
        }
        int[] digits = new int[count];
        tempNum = num; 
        for (int i = 0; i < count; i++) {
            digits[i] = tempNum % 10;  
            tempNum /= 10;  
        }
		//displaying results
        System.out.println("Reversed number: ");
        for (int i = 0; i < count; i++) {
            System.out.println(digits[i]);
        }
        System.out.println();
    }
}
