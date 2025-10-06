import java.util.Scanner;
class Calendar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        int startDay = input.nextInt();
        int[][] calendar = generateCalendar(days, startDay);
        displayCalendar(calendar);
    }
    public static int[][] generateCalendar(int days, int startDay) {
        int rows = (days + startDay - 1) / 7 + 1;
        int[][] cal = new int[rows][7];
        int current = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < 7; j++) {
                if (i == 0 && j < startDay - 1) continue;
                if (current > days) break;
                cal[i][j] = current++;
            }
        }
        return cal;
    }
    public static void displayCalendar(int[][] calendar) {
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");
        for (int[] week : calendar) {
            for (int day : week) {
                if (day == 0) {
					System.out.print("    ");
				}
                else {
					System.out.printf("%3d ", day);
				}
            }
            System.out.println();
        }
    }
}
