import java.util.Scanner;
class Bonus {
	public static void main(String[] args) {
		//input the salary
		Scanner input = new Scanner(System.in);
		System.out.println("enter the salary:");
		double salary = input.nextDouble();
		System.out.println("enter the years of service");
		int years = input.nextInt();
		if (years>5) {
			double bonusAmount = salary*0.05;
			System.out.println("the bonus amount of employees is" + bonusAmount);
		}
		else {
			System.out.println("the employees years of service is less than 5 years");
		}
	}
}