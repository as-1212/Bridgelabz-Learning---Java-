import java.util.Scanner;
class FeeDiscsount {
	public static void main(String[]args) {
	Scanner input = new Scanner(System.in);
	System.out.println("enter your fee: ");
	float fee = input.nextFloat();
	System.out.println("enter your Discount : ");
	float discountPercent = input.nextFloat();
	float Discount = (discountPercent/100)*fee;
    float FinalFee = fee-Discount;
    System.out.println(" The discount amount is INR"+discountPercent+"% and final discounted fee is INR" +FinalFee);
	}
}