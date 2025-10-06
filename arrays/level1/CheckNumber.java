import java.util.Scanner;
class CheckNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        // Input the numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
        // Checking the conditions for a number to be positive,negative and zero
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                System.out.println("Number " + numbers[i] + " is positive and " + (numbers[i] % 2 == 0 ? "even" : "odd"));
            } 
			else if (numbers[i] < 0) {
                System.out.println("Number " + numbers[i] + " is negative.");
            } 
			else {
                System.out.println("Number " + numbers[i] + " is zero.");
            }
        }
        // displaying results 
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("The first and last numbers are equal.");
        } 
		else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("The first number is greater than the last.");
        } 
		else {
            System.out.println("The first number is less than the last.");
        }
    }
}
