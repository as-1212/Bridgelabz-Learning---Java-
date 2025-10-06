import java.util.Random;
import java.util.Scanner;
class Matrix {
    public static int[][] createRandomMatrix(int rows, int cols) {
        Random rand = new Random();
        int[][] matrix = new int[rows][cols];       
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextInt(10); 
            }
        }       
        return matrix;
    }
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }
    public static int[][] addMatrices(int[][] A, int[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[rows][cols];       
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = A[i][j] + B[i][j];
            }
        } 
        return result;
    }
    public static int[][] subtractMatrices(int[][] A, int[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[rows][cols];        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = A[i][j] - B[i][j];
            }
        }      
        return result;
    }
    public static int[][] multiplyMatrices(int[][] A, int[][] B) {
        int rowsA = A.length;
        int colsA = A[0].length;
        int colsB = B[0].length;      
        int[][] result = new int[rowsA][colsB];       
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        } 
        return result;
    }
    public static int[][] transposeMatrix(int[][] A) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] transpose = new int[cols][rows];      
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                transpose[i][j] = A[j][i];
            }
        }      
        return transpose;
    }
    public static int determinant2x2(int[][] matrix) {
        return (matrix[0][0] * matrix[1][1]) - (matrix[0][1] * matrix[1][0]);
    }
    public static double[][] inverse2x2(int[][] matrix) {
        int det = determinant2x2(matrix);  
        if (det == 0) {
            return null; 
        }       
        double[][] inverse = new double[2][2];     
        inverse[0][0] = matrix[1][1] / (double) det;
        inverse[0][1] = -matrix[0][1] / (double) det;
        inverse[1][0] = -matrix[1][0] / (double) det;
        inverse[1][1] = matrix[0][0] / (double) det;      
        return inverse;
    }
    public static void printMatrixDouble(double[][] matrix) {
        for (double[] row : matrix) {
            for (double val : row) {
                System.out.printf("%8.3f", val);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of rows for matrices: ");
        int rows = input.nextInt();
        System.out.println("Enter number of columns for matrices: ");
        int cols = input.nextInt();
        int[][] A = createRandomMatrix(rows, cols);
        int[][] B = createRandomMatrix(rows, cols);
        System.out.println("\nMatrix A:");
        printMatrix(A);
        System.out.println("\nMatrix B:");
        printMatrix(B);
        System.out.println("\nAddition of A and B:");
        printMatrix(addMatrices(A, B));
        System.out.println("\nSubtraction of A and B:");
        printMatrix(subtractMatrices(A, B));
        if (cols == rows) { 
            System.out.println("\nMultiplication of A and B:");
            printMatrix(multiplyMatrices(A, B));
        } 
		else {
            System.out.println("\nMultiplication not possible with given matrices.");
        }
        System.out.println("\nTranspose of A:");
        printMatrix(transposeMatrix(A));
        if (rows == 2 && cols == 2) {
            int det = determinant2x2(A);
            System.out.println("\nDeterminant of A: " + det);
            double[][] inv = inverse2x2(A);
            if (inv != null) {
                System.out.println("\nInverse of A:");
                printMatrixDouble(inv);
            } 
			else {
                System.out.println("\nInverse does not exist (determinant is zero).");
            }
        } 
		else {
            System.out.println("\nDeterminant and Inverse operations are supported only for 2x2 matrices.");
        }
    }
}
