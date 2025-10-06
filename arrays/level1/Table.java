import java.util.Scanner;
class Table {
	public static void main(String[]args){
		//input the number
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num =input.nextInt();
		int[] numbers = new int[11];
		//calculating the table and displaying results
		for(int i =1 ;i<numbers.length ;i++){
			  numbers[i] = i*num;
			  System.out.println(num + "*" + i + "=" + numbers[i]);
		}
	}
}