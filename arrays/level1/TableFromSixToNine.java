import java.util.Scanner;
class TableFromSixToNine {
    public static void main(String[] args) {
        //input the number
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number between 6 and 9: ");
        int num = input.nextInt();        
        //calculating the table and printing results
        if (num >= 6 && num <= 9) {
            for (int i = 1; i <= 10; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }
        } 
		else {
            System.out.println("Invalid Input");
        }
    }
}
