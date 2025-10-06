import java.util.Scanner;
class KgToPound {
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input the values
     
	 System.out.println("weight: ");
	 double weight = input.nextDouble();
	 
	 //calculation
	 
	 double pound = weight/2.2;
	 
	 //display result
	 
	 System.out.println(" The weight of the person in pound is" +pound+ "  and in kg is" +weight);
	 }
}
	 