import java.util.Scanner;
class HarshadNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = input.nextInt();
        int sum = 0;
        int orgNum = num;
        // Calculating the sum of the digits
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        if (orgNum % sum == 0) {
            System.out.println(orgNum + " is a Harshad Number");
        } 
		else {
            System.out.println(orgNum + " is not a Harshad Number");
        }
    }
}
