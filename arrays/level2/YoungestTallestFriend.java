import java.util.Scanner;
class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //input the array elements
        int[] ages = new int[3];
        double[] heights = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter age of friend " + (i + 1) + ": ");
            ages[i] = input.nextInt();
            System.out.println("Enter height of friend " + (i + 1) + ": ");
            heights[i] = input.nextDouble();
        }
		// Find youngest and tallest friend
        int yIndex = 0, tIndex = 0;
        for (int i = 1; i < 3; i++) {
            if (ages[i] < ages[yIndex]) {
				yIndex = i;
			}
            if (heights[i] > heights[tIndex]) {
				tIndex = i;
			}
        }
       // displaying results
        System.out.println("Youngest friend is: Friend " + (yIndex + 1));
        System.out.println("Tallest friend is: Friend " + (tIndex + 1));
    }
}
