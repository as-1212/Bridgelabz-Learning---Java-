import java.util.Scanner;
class Table {
	public static void main(String[] args) {
		//input the number
		Scanner input = new Scanner(System.in);
		System.out.println("enter the number:");
		int number = input.nextInt();
		//calculate the table
		for(int i=6;i<=9;i++) {
			int mult = number*i;
			System.out.println(number + "*" + i + "=" + mult);
		}
	}
}