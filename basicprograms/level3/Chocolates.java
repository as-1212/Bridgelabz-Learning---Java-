import java.util.Scanner;
class Chocolates{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input the values

	 System.out.println("Number of chocolate: ");
	 int chocolate = input.nextInt();
	 System.out.println("Number of children : ");
	 int children = input.nextInt();
	 
	 //calculation
	 int div = chocolate/children;
	 int remaining = chocolate%children;
	 
	 //dispaly result
	 System.out.println("The number of chocolates each child gets is " +div+ " and the number of remaining chocolates are " +remaining);
     }
}	 
	 