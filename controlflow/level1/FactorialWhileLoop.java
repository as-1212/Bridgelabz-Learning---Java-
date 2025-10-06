import java.util.Scanner;
class FactorialWhileLoop{
     public static void main(String[] args){
	     Scanner input = new Scanner(System.in);
		 
		 //input the number
		 System.out.println("Enter number :");
		 int num = input.nextInt();
		 long factorial = 1;
		 int i =1;
		 //calculating factorial
		 while(i<=num){
		 factorial *= i;
		 i++;
		 }
		 //print the results
		 System.out.println("Factorial of "+num+" is:" + factorial);
	} 
}