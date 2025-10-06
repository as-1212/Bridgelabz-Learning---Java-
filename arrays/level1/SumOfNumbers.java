import java.util.Scanner;
class SumOfNumbers {
    public static void main(String[] args) {
		// input the numbers
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;
		// checking if number is 0 or negative and calculating total
        while (index < numbers.length) {
            System.out.println("Enter a number: ");
            double num = input.nextDouble();
            if (num <= 0) {
				break;
			}
            numbers[index] = num;
            total += num;
            index++;
        }
        // Display results
        System.out.println("Numbers entered: ");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
        }
        System.out.println("Total sum: " + total);
    }
}
