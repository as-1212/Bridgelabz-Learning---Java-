import java.util.Scanner;
class LeapYear {
    public static void main(String[] args) {
		//input the year
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a year: ");
        int year = input.nextInt();
		//checking if it is a leap year or not
		if (year >= 1582) {
            if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
                System.out.println(year + " is a Leap Year.");
            } 
			else {
                System.out.println(year + " is not a Leap Year.");
            }
        } 
		else {
            System.out.println("invalid input.");
        }
    }
}
