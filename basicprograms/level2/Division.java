import java.util.Scanner;
class Division{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	 System.out.println("Enter number1: ");
	 double number1 = input.nextDouble();
	 System.out.println("Enter number2: ");
     double number2 = input.nextDouble();
	 
	 //calculation
	 double quotient = number1/number2;
	 double remainder = number1%number2;
	 
	 //display result
	 System.out.println("The Quotient is "+quotient+ " and Reminder is " +remainder+ " of two number " +number1+ " and " +number2);
     }
}