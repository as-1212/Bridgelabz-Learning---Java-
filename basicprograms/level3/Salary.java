import java.util.Scanner;
class Salary{
     public static void main(String[] args){
	 Scanner input = new Scanner (System.in);
	 //input
	
	 System.out.println("Enter salary: ");
	 int salary = input.nextInt();
	 System.out.println("Enter bonus: ");
	 int bonus = input.nextInt();
	 
	 //calculation
	 int income = salary + bonus;
	 
	 //display result
	 System.out.println("The salary is INR" +salary+ " and bonus is INR " +bonus+ ". Hence Total Income is INR " +income);
	 }
}
	 