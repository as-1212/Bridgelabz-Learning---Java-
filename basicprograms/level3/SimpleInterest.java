import java.util.Scanner;
class SimpleInterest{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input the values

	 System.out.println("Pricipal: ");
	 double principal = input.nextDouble();
	 System.out.println("Rate of Intrest: ");
	 double rateOfInterest = input.nextDouble();
	 System.out.println("Time: ");
	 double time = input.nextDouble();
	 
	 //calculation
	 double simpleInterest = (principal*rateOfInterest*time)/100 ;
	 
	 //display result
	 System.out.println("The Simple Interest is " +simpleInterest+ " for Principal" +principal+ " ,Rate of Interest" + rateOfInterest+ " and Time" +time);
	 }
}
	 