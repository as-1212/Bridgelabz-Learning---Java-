import java.util.Scanner;
class TriangleArea{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	 System.out.println("Enter base: ");
	 double base = input.nextDouble();
	 System.out.println("Enter height: ");
	 double height = input.nextDouble();
	 
	 //calculation in cm
	 double areaOfTriangle = 0.5 * base * height;
	 //calculation in inches ( 1 inch = 2.54cm)
	 double inchesAreaOfTriangle  = areaOfTriangle/2.54;
	 // calculation in feet ( 1 foot= 12inch)
	 double feetAreaOfTriangle = inchesAreaOfTriangle/12;
	 
	 //display result
	 System.out.println("Area of Triangle in cm is " +areaOfTriangle+ " in inches is " +inchesAreaOfTriangle+ "in feet is " +feetAreaOfTriangle);
	 }
}
