import java.util.Scanner;
class TriangularPark {
    public static double calculateRounds(double a, double b, double c) {
        double perimeter = a + b + c;
        return 5000 / perimeter; // 5 km = 5000 meters;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 3 sides of the triangle (in m): ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double rounds = calculateRounds(a, b, c);
        System.out.println("Number of rounds to complete 5km: " + rounds);
    }
}
