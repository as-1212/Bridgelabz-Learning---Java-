import java.util.Scanner;
class QuotientRemainder {
	public static int[] findRemainderAndQuotient(int number,int divisor) {
		int quotient = number/divisor;
		int remainder = number%divisor;
		return new int[] {quotient,remainder};
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("enter the number and divisor:");
		int number = input.nextInt();
		int divisor = input.nextInt();
		int[] result = findRemainderAndQuotient(number,divisor);
		System.out.println("quotient is:"+result[0]+",remainder is:"+result[1]);
	}
}