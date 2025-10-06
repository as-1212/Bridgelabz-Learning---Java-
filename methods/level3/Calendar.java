import java.util.Scanner;
class Calendar {
    public static String getMonthName(int month) {
        String[] months = { "", "January", "February", "March", "April", "May", "June", "July","August", "September", "October", "November", "December" };
        return months[month];
    }
    public static boolean isLeapYear(int year) {
        if (year % 4 != 0) {
			return false;
		}
        else if (year % 100 != 0) {
			return true;
		}
        else {
			return year % 400 == 0;
		}
    }
    public static int getDaysInMonth(int month, int year) {
        int[] days = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        if (month == 2 && isLeapYear(year)) {
            return 29;
        } 
		else {
            return days[month];
        }
    }
    public static int getFirstDayOfMonth(int month, int year) {
        int d = 1;
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0/4 - y0/100 + y0/400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;
        return d0;
    }
    public static void displayCalendar(int month, int year) {
        System.out.println("     " + getMonthName(month) + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");
        int firstDay = getFirstDayOfMonth(month, year);
        int daysInMonth = getDaysInMonth(month, year);
        for (int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }
        for (int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%3d ", day);
            if (((day + firstDay) % 7 == 0) || (day == daysInMonth)) {
                System.out.println();
            }
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter month (1-12): ");
        int month = input.nextInt();
        System.out.println("Enter year: ");
        int year = input.nextInt();
        displayCalendar(month, year);
    }
}
