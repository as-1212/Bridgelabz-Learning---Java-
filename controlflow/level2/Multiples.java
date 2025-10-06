import java.util.Scanner;
class Multiples{
    public static void main(String[] args) {
        //input the number
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = input.nextInt();
		//calculating the multiples
        for (int i = 100; i > 0; i--) {
            if (i % number == 0) { 
                System.out.println("the multiples of the number are:" + i); 
            }
        }
    }
}
