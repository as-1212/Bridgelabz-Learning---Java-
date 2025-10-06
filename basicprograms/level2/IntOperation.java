import java.util.Scanner;
class IntOperation {
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	
	 System.out.println("Enter a: ");
	 int a = input.nextInt();
	 System.out.println("Enter b: ");
     int b = input.nextInt();
	 System.out.println("Enter c: ");
	 int c = input.nextInt();
	 
	 //calculation
	 int res1 = a + b *c;
	 int res2 = a * b + c;
	 int res3 = c + a / b;
	 int res4 = a % b + c;
	 
	 //display result
	 System.out.println("The results of Int Operations are " +res1+ "," +res2+ "," +res3+ " and " +res4);
	 }
}