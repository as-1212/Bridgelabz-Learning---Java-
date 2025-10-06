import java.util.Scanner;
class SmallestNumber {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("enter first number:");
		int num1 = input.nextInt();
		System.out.println("enter second number:");
		int num2 = input.nextInt();
		System.out.println("enter third number:");
		int num3 = input.nextInt();
		if (num1<num2 && num1<num3) {
			System.out.println("is the first number smallest? YES");
		}
		else {
			System.out.println("is the first number smallest? NO");
		}
	}
}