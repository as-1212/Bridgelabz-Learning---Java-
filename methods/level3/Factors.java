import java.util.Scanner;
import java.util.Arrays;
class Factors {
    public static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
				count++;
			}
        }
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }
        return factors;
    }
    public static int sum(int[] arr) {
        int total = 0;
        for (int num : arr) {
			total += num;
		}
        return total;
    }
    public static int product(int[] arr) {
        int prod = 1;
        for (int num : arr) {
			prod *= num;
		}
        return prod;
    }
    public static double sumOfSquares(int[] arr) {
        double sum = 0;
        for (int num : arr) {
			sum += Math.pow(num, 2);
		}
        return sum;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number to find its factors: ");
        int number = input.nextInt();
        int[] factors = findFactors(number);
        System.out.println("Factors: " + Arrays.toString(factors));
        System.out.println("Sum: " + sum(factors));
        System.out.println("Sum of Squares: " + sumOfSquares(factors));
        System.out.println("Product: " + product(factors));
    }
}
