import java.util.Scanner;
class Square{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
     System.out.println("Enter perimeter: ");
	 double perimeter = input.nextDouble();
	 
	 //calculation
	 double sideOfSquare = perimeter/4;
	 
	 // display result
	 System.out.println("The lenght of the side is " +sideOfSquare+ "whose perimeter is " +perimeter);
	 }
}