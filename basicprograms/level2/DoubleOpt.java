import java.util.Scanner;
class DoubleOpt{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //give the input
	
	 System.out.println("Enter a: ");
	 double a = input.nextDouble();
	 System.out.println("Enter b: ");
     double b = input.nextDouble();
	 System.out.println("Enter c: ");
	 double c = input.nextDouble();
	 
	 //calculation
	 double res1 = a + b *c;
	 double res2 = a * b + c;
	 double res3 = c + a / b;
	 double res4 = a % b + c;
	 
	 //display result
	 System.out.println("The results of double Operations are " +res1+ "," +res2+ "," +res3+ " and " +res4);
	 }
}