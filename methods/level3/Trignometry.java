import java.util.Scanner;
class Trignometry {
	public double[] calculateTrignometricFunctions(double angle) {
		double rad = Math.toRadians(angle);
		double sin = Math.sin(rad);
		double cos = Math.cos(rad);
		double tan = Math.tan(rad);
		return new double[] {sin,cos,tan};
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("enter angle(in deg):");
		double angle = input.nextDouble();
		double[] results = calculateTrignometricFunctions(angle);
		System.out.printf("Sine of %.2f = %.4f\n",angle,results[0]);
		System.out.printf("Cosine of %.2f = %.4f\n",angle,results[1]);
		System.out.printf("Tangent of %.2f = %.4f\n",angle,results[2]);
		}
}