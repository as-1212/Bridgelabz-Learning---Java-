import java.util.Scanner;
class CopyArrays{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Input the rows and columns
        System.out.println("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.println("Enter number of columns: ");
        int cols = input.nextInt();
        
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = input.nextInt();
            }
        }
        // Copying to 1d array
        int[] array = new int[rows * cols];
        int index = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[index++] = matrix[i][j];
            }
        }
        // Display the results
        System.out.println("Elements in the 1D array:");
        for (int i : array) {
            System.out.print(i + " ");
        }
    }
}
