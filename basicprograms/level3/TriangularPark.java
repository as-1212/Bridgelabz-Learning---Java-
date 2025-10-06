import java.util.Scanner;
class TriangularPark{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	 int distance = 5;
	 System.out.println(" side1: ");
	 double side1 = input.nextDouble();
	 System.out.println("Enter side2 : ");
	 double side2 = input.nextDouble();
	 System.out.println("Enter side3 : ");
	 double side3 = input.nextDouble();

     //Calculation
	 double perimeter = side1 + side2 + side3;
	 
	 double noOfRounds = distance/perimeter;
	 
	 // dispaly result
	 System.out.println("The total number of rounds the athlete will run is " + noOfRounds+ " to complete 5 km");
     }
}	 