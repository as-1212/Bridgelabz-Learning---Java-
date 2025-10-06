import java.util.Scanner;
class WindChill { 
	public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }
    public static void main(String[] args) {
		WindChill sc = new WindChill();
        Scanner input = new Scanner(System.in);
        System.out.println("Enter temperature and wind speed: ");
        double temperature = input.nextDouble();
        double windSpeed = input.nextDouble();
        System.out.println("Wind Chill: " + sc.calculateWindChill(temperature, windSpeed));
    }
}
