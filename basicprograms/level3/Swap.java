import java.util.Scanner;
class Swap{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input the numbers
	
	 System.out.println("Enter number1 : ");
	 int number1 = input.nextInt();
	 System.out.println("Enter number2 : ");
	 int number2 = input.nextInt();
	 
	 //calculation
	 int temp = number1;
	 number1 = number2;
	 number2 = temp;
	 
	 //display swapped number
	 System.out.println("The swapped number1 is " +number1+ " and number2 is " +number2);
	 }
}
	 