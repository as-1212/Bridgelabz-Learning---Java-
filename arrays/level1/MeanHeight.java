import java.util.Scanner;
class MeanHeight {
    public static void main(String[] args) {
		//input the array
        Scanner input = new Scanner(System.in);
        double[] heights = new double[11];
        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            System.out.println("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();
            sum += heights[i];
        }
        // Calculating the mean height and displaying results
        double mean = sum / heights.length;
        System.out.println("The mean height of the team is: " + mean);
    }
}
