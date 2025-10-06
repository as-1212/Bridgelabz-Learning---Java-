import java.util.Scanner;
class FactorialForLoop{
     public static void main(String[] args){
	     Scanner input = new Scanner(System.in);
		 //input the number
		 System.out.println("Enter number :");
		 int num = input.nextInt();
		 long factorial = 1;
		 //calculate factorial
		 for(int i = 1;i<=num; i++){
		 factorial *= i;
		 }
		 //print the result
		 System.out.println("Factorial of "+num+" is:" + factorial);
	} 
}