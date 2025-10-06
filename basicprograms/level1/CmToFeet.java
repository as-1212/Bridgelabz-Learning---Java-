import java.util.Scanner;
class CmToFeet {
	public static void main(String[]args){
		// input the height 
		
		Scanner input = new Scanner(System.in);
		System.out.println("enter height in cm: ");
		double cm = input.nextFloat();
		double feet;
		//calculation
		
		double inches=cm/2.53;
		feet = inches/12;
		// display results
		
		System.out.println("Your Height in cm is"+cm+" while in feet is"+feet+ "and inches is"+inches);
	}
}