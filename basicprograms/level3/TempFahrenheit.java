import java.util.Scanner;
class TempFarenheit{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	
	 System.out.println("Enter temperature: ");
	 int temperature = input.nextInt();
	 
	 //calculation
	 double celcius = (temperature-32)*5/9;
	 
	 //display result
	 System.out.println("The" +temperature+ " celcius is " +celcius+ "farenheit");
	 }
}