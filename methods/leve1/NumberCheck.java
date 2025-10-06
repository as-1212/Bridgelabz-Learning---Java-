import java.util.Scanner;
class NumberCheck {
    public static int checkNumber(int num) {
        if (num > 0) {
			return 1;
		}
        else if (num < 0) {
			return -1;
		}
        else {
			return 0;
		}
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = input.nextInt();
        int result = checkNumber(num);
        System.out.println("Result: " + (result == 1 ? "Positive" : result == -1 ? "Negative" : "Zero"));
    }
}
