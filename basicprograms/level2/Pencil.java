import java.util.Scanner;
class Pencil {
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	 System.out.println("Enter unitprice: ");
	 double unitprice = input.nextDouble();
	 System.out.println("Enter quantity: ");
     double quantity = input.nextDouble();

     //calcultion
	 double totalprice = unitprice*quantity;
	 
	 //display result
	 System.out.println("The total purchase price is INR " +totalprice+ " if the quantity " +quantity+ " and unitprice is INR " +unitprice);
	 }
}