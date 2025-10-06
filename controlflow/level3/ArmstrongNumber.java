import java.util.Scanner;
class ArmstrongNumber {
    public static void main(String[] args) {
		//input the number
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        int orgNumber = number;
        int sum = 0;
		//checking if it is an armstrong number and displaying results
        while (number != 0) {
            int digit = number % 10;
            sum += digit * digit * digit; 
            number /= 10;
        }
        if (sum == orgNumber) {
            System.out.println(orgNumber + " is an Armstrong number");
        } 
		else {
            System.out.println(orgNumber + " is not an Armstrong number");
        }
    }
}
