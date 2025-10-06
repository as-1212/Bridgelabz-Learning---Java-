import java.util.Scanner;
class SumForLoop{
     public static void main(String[] args){
	     Scanner input = new Scanner(System.in);
		 //input the number
		 System.out.println("Enter number :");
		 int num = input.nextInt();
		 int sum = 0;
		 //calculating sum
		 for(int i =1;i<=num;i++){
		 sum += i;
		 }
	     int total = num*(num+1)/2;
		 //print the results
		 System.out.println("sum by for loop:"+sum);
		 System.out.println("sum using formula:"+total);
		 //comparing the results
		 if(sum == total){
		 System.out.println("both result are same");
		 }
		 else {
		 System.out.println("both result are not same");
		 }
	}
}