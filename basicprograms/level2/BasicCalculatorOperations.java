import java.util.Scanner;
class BasicCalculatorOperations {
	public static void main(String[]args) {
		Scanner input = new Scanner(System.in);
		System.out.println("enter the number1:");
		float number1 = input.nextFloat();
		System.out.println("enter the number2:");
		float number2 = input.nextFloat();
		float add = number1 + number2;
		float subtract = number1 - number2;
		float product = number1*number2;
		float division = number1/number2;
		System.out.println("The addition, subtraction, multiplication and division value of 2 numbers" + number1 + "and" + number2 + "is" + add + "," + subtract + "," + product + "," + division + ".");
	}
}