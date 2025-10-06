import java.util.Scanner;
class CountNumberOfDigits {
    public static void main(String[] args) {
		//input the number
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        int count = 0;
		//count the number of digits
		while (number != 0) {
            number /= 10;
            count++;
        }
		//print the results
        System.out.println("Number of digits: " + count);
    }
}
