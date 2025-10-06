import java.util.Scanner;
class SpringSeason {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		//input the months and days
		System.out.println("enter the months:");
		int months = input.nextInt();
		System.out.println("enter the days:");
		int days = input.nextInt();
		//checking if it is a spring season
		boolean isSpring = (months==3 && days>=20 && days<=31) || (months==4 && days>=1 && days<=30) || (months==5 && days>=1 && days<=31) || (months==6 && days>=1 && days<=20);
		if (isSpring) {
			System.out.println("Its a Spring Season");
		}
		else {
			System.out.println("Not a Spring Season");
		}
	}
}