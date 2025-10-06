import java.util.Scanner;
class CheckNumber {
	public static void main(String[] args) {
		//input the number
		Scanner input = new Scanner(System.in);
		System.out.println("enter the number:");
		int number = input.nextInt();
		//check if the number is positive
		if (number>0) {
			System.out.println("positive");
		}
		//check if the number is negative
		else if (number<0) {
			System.out.println("negative");
		}
		//check if the number is zero
		else {
			System.out.println("zero");
		}
	}
}