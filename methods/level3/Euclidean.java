import java.util.Scanner;
class Euclidean {
    public static double findDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        double[] result = new double[2];
        double m = (y2 - y1) / (x2 - x1);
        double b = y1 - m * x1;
        result[0] = m;
        result[1] = b;
        return result;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter x1: ");
        double x1 = input.nextDouble();
        System.out.println("Enter y1: ");
        double y1 = input.nextDouble();
        System.out.println("Enter x2: ");
        double x2 = input.nextDouble();
        System.out.println("Enter y2: ");
        double y2 = input.nextDouble();
        double distance = findDistance(x1, y1, x2, y2);
        System.out.println("Euclidean Distance between points: " + distance);
        double[] lineEquation = findLineEquation(x1, y1, x2, y2);
        System.out.println("Equation of the line: y = " + lineEquation[0] + "x + " + lineEquation[1]);
    }
}
