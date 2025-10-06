import java.util.Scanner;
class LeapYear {
    public static boolean isLeapYear(int year) {
        if (year < 1582) {
			return false;
		}
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a year: ");
        int year = input.nextInt();
        if (year < 1582) {
            System.out.println("Leap Year checking valid only for year >= 1582");
        } 
		else {
            System.out.println(year + " is " + (isLeapYear(year) ? "" : "not ") + "a Leap Year");
        }
    }
}
