import java.util.Scanner;
class EligibleToVote {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		//input the age
		System.out.println("enter the person's age");
		int age = input.nextInt();
		//checking if the person is eligible to vote
		if (age>18) {
			System.out.println("The person's age is" + age + "and can vote.");
		}
		else {
			System.out.println("The person's age is" + age + "and cannot vote.");
		}
	}
}