import java.util.Scanner;
class FizzBuzzFor {
	public static void main(String[] args) {
		//input the number
		Scanner input = new Scanner(System.in);
		System.out.println("enter the numbers you want to check:");
		int count = input.nextInt();
		//finding fizz and buzz
		for (int i = 0;i < count;i++) {
			System.out.println("enter a number:");
			int number = input.nextInt();
			if (number>0) {
				if (number%3==0 && number%5==0) {
					System.out.println("FizzBuzz");
				}
				else if (number%3==0) {
					System.out.println("Fizz");
				}
				else if (number%5==0) {
					System.out.println("Buzz");
				}
				else {
					System.out.println(i);
				}
			}
			else {
				System.out.println("It is not a positive number");
			}
		}
	}
}