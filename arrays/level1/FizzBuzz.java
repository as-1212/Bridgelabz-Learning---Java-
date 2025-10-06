import java.util.Scanner;
class FizzBuzz {
    public static void main(String[] args) {
		//input the array
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a positive integer: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("enter a positive integer.");
            return;
        }
        String[] results = new String[number + 1];
        for (int i = 1; i <= number; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } 
			else if (i % 3 == 0) {
                results[i] = "Fizz";
            } 
			else if (i % 5 == 0) {
                results[i] = "Buzz";
            } 
			else {
                results[i] = Integer.toString(i);
            }
        }
        // Print the results
        for (int i = 1; i <= number; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }
    }
}
