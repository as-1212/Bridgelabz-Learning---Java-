import java.util.Scanner;
class LargestNumber {
	public static void main(String[] args) {
		//input
		Scanner input = new Scanner(System.in);
		//input first number
		System.out.println("enter first number:");
		int num1 = input.nextInt();
		//input second number
		System.out.println("enter second number:");
		int num2 = input.nextInt();
		//input third number
		System.out.println("enter third number:");
		int num3 = input.nextInt();
		//checking if first number is largest
		if (num1>num2 && num1>num3) {
			System.out.println("Is the first number the largest? YES");
		}
		//checking if second number is largest
		else if (num2>num1 && num2>num3) {
			System.out.println("Is the second number the largest? YES");
		}
		//
		else {
			System.out.println("Is the third number the largest? YES");
		}
	}
}