import java.util.Scanner;
class NumberCheck {
    public static boolean isPositive(int num) {
        return num >= 0;
    }
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }
    public static int compare(int a, int b) {
        if (a > b) {
			return 1;
		}
        else if (a < b) {
			return -1;
		}
        return 0;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
            if (!isPositive(numbers[i])) {
                System.out.println("Negative number.");
            } 
			else {
                System.out.println(isEven(numbers[i]) ? "Even" : "Odd");
            }
        }
        int result = compare(numbers[0], numbers[4]);
        if (result == 0) {
			System.out.println("First and last numbers are equal.");
		}
        else if (result == 1) {
			System.out.println("First number is greater.");
		}
        else {
			System.out.println("First number is less.");
		}
    }
}
