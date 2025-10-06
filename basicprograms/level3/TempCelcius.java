import java.util.Scanner;
class TempCelcius{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //enter the temperature in celcius	
	 System.out.println("Enter temperature : ");
	 int temperature = input.nextInt();
	 
	 //calculation
	 double farenheit = ( temperature * 9/5) + 32;
	 
	 //display result
	 System.out.println("The" +temperature+ " celcius is " +farenheit+ "farenheit");
	 }
}
