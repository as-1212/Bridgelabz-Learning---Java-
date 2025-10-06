import java.util.Scanner;
class KmToMiles {
	public static void main(String[]args)
	{
		Scanner input = new Scanner(System.in);
		System.out.println("enter a km:");
		double km = input.nextDouble();
		double mile = 1.6;
		double converted = km*mile;
		System.out.println( "The total miles is"+converted+ "mile for the given"+km+ "km");
	}
}


