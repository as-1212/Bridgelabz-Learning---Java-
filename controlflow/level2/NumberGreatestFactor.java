import java.util.Scanner; 
class NumberGreatestFactor {
    public static void main(String[] args) {
        //input the number
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = input.nextInt();
        int greatestFactor = 1;
		//calculating the greatest factor
        for (int i = number - 1; i > 0; i--) {
            if (number % i == 0) { 
                greatestFactor = i; 
                break; 
            }
        }
		//print the results
        System.out.println("The greatest factor of " + number + " is: " + greatestFactor);
    }
}
