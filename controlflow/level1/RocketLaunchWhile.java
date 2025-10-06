import java.util.Scanner;
class RocketLaunchWhile {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int c = 0;
		while (c < 5) {
			c++;
			System.out.println("countdown:" + c);
		}
	}
}