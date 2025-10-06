import java.util.Scanner;
class PrimeNumber {
    public static void main(String[] args) {
		//input the number
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        boolean isPrime = true;
		//checking if it is a prime number and displaying results
		if (number <= 1) {
            isPrime = false;
        } 
		else {
            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        if (isPrime) {
            System.out.println(number + " is a Prime Number.");
        } 
		else {
            System.out.println(number + " is not a Prime Number.");
        }
    }
}
