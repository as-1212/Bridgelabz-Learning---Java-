import java.util.Scanner;
class HandShakes{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input the values
       
	 System.out.println("Number of Students: ");
	 int n = input.nextInt();
	 
	 //calculation
	 int noOfHandshake = (n * (n-1))/2;
	 
	 //display result
	 System.out.println("Maximum number of handshakes are " +noOfHandshake);
	 }
}