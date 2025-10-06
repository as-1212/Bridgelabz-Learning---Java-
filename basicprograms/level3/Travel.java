import java.util.Scanner;
class Travel {
     public static void main(String[] args) {
	 Scanner input = new Scanner (System.in);
	 //input the values
	 
	 System.out.println("Enter Name : ");
	 String Name = input.nextLine();
	
	 System.out.println("Enter fromcity : ");
	 String fromCity = input.nextLine();
	 System.out.println("Enter viacity : ");
	 String viaCity = input.nextLine();
	 System.out.println("Enter toCity : ");
	 String toCity = input.nextLine();
	 
	
	 System.out.println("Enter distanceFromToVia: ");
	 double distanceFromToVia = input.nextDouble();
	 System.out.println("Enter distanceViaToFinalCity: ");
	 double distanceViaToFinalCity = input.nextDouble();
	 
	 System.out.println("Enter timeFromToVia : ");
	 int timeFromToVia = input.nextInt();
	 System.out.println("Enter timeViaToFrom : ");
	 int timeViaToFrom = input.nextInt();
	 
	 //calculation
	 double totalDistance = distanceFromToVia + distanceViaToFinalCity;
	 int totalTime = timeFromToVia + timeViaToFrom;
	 
	 //display result
	  System.out.println("The Total Distance travelled by " +Name+ " from " +fromCity + " to " + toCity + " via " + viaCity+ " is " + totalDistance + " km and the Total Time taken is " + totalTime + " minutes");
     }
}
	 
	 
	 
	 
	 
	 