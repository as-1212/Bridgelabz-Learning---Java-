import java.util.Scanner;
class Distance{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	 System.out.println("Enter distance: ");
	 double distance = input.nextDouble();
	 
	 //calculation
	 double yards = distance/3;
	 double miles = yards/1760;
	 
	 //display result
	 System.out.println("distance in feet is " +distance+ " while in yards is " +yards+ " and in miles is " +miles);
	 }
}