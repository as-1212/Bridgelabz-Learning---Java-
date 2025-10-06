import java.util.Scanner;
class SumOfNumbersZeroAndNegative {
    public static void main(String[] args) {
		//input from user
        Scanner input = new Scanner(System.in);
        double total = 0.0;
        double numbers;
		System.out.println("Enter numbers to sum (enter 0 to stop): ");
		//use the condition to run loop
        while (true) {
            numbers = input.nextDouble();
            if (numbers == 0 || numbers<0) 
				break;
				total += numbers;
        }
		//print the sum
        System.out.println("Total sum: " + total);
        
    }
}