import java.util.Scanner;
class SumWhileLoop{
     public static void main(String[] args){
	     Scanner input = new Scanner(System.in);
		 //input the numbers 
		 System.out.println("Enter number :");
		 int num = input.nextInt();
		 int sum = 0;
		 int i =1;
		 //calculate the sum
		 while(i<=num){
		 sum += i;
		 i++;
		 }
	     int total = num*(num+1)/2;
		 //print the results
		 System.out.println("sum by while loop:"+sum);
		 System.out.println("sum using formula:"+total);
		 //compare the results
		 if(sum == total) {
		 System.out.println("both result are same");
		 }
		 else {
		 System.out.println("both result are not same");
		 }
	}
}