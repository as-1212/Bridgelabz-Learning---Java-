import java.util.Scanner;
class PowerOfNumber {
    public static void main(String[] args) {
        //input the number
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:");
        int number = input.nextInt();
        System.out.println("Enter the power:");
        int power = input.nextInt();
        int result = 1;
		//calculating the power of a number
        for (int i = 1; i <= power; i++) {
            result *= number; // Multiply result by the number
        }
		//print the result
        System.out.println(number + " raised to the power of " + power + " is: " + result);
    }
}
