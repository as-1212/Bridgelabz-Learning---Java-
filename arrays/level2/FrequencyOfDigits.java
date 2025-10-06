import java.util.Scanner;
class FrequencyOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		//Input the number
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        //Calculating the frequency 
        int[] frequency = new int[10];
        while (number > 0) {
            int digit = number % 10;
            frequency[digit]++;
            number /= 10;
        }
        //Displaying results
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " appears " + frequency[i] + " times.");
            }
        }
    }
}
