import java.util.Scanner;
class AbundantNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = input.nextInt();
		int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }
        if (sum > num) {
            System.out.println(num + " is an Abundant Number");
        } 
		else {
            System.out.println(num + " is not an Abundant Number");
        }
    }
}
