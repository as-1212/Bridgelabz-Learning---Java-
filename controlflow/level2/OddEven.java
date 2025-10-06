import java.util.Scanner;
class OddEven {
	public static void main(String[] args) {
		//input the number
		Scanner input = new Scanner(System.in);
		System.out.println("enter the number:");
		int number = input.nextInt();
		//check if the number is odd
		if (number>0) {
			for(int i = 1;i<=number;i++) {
				if(i%2==0) {
					System.out.println("the number" + i + "is an even number");
				}
				else {
					System.out.println("the number" + i + "is an odd number");
				}
			}
		}
		else {
			System.out.println("it is not a positive number");
		}
	}
}