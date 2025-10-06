import java.util.Scanner;
class FactorsOfANumber {
    public static void main(String[] args) {
        //input the number
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = input.nextInt();
		//calculating the factors
        for (int i = 1; i < number; i++) {
            if (number % i == 0) { 
                System.out.println("the factors are:" + i);
            }
        }
    }
}
