package PRACTICE;
import java.util.Scanner;

public class CramersRule {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of variables:");
        int n = scanner.nextInt();

        double[][] matrix = new double[n][n+1];

        System.out.println("Enter the augmented matrix (coefficients and constants):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n+1; j++) {
                matrix[i][j] = scanner.nextDouble();
            }
        }

        double[] result = solveUsingCramersRule(matrix);
        if (result == null) {
            System.out.println("No unique solution exists for the given system of equations.");
        } else {
            System.out.println("Solution:");
            for (int i = 0; i < n; i++) {
                System.out.println("x" + (i+1) + " = " + result[i]);
            }
        }

        scanner.close();
    }

    public static double[] solveUsingCramersRule(double[][] matrix) {
        int n = matrix.length;
        double[] result = new double[n];
        double determinant = determinant(matrix);

        if (determinant == 0)
            return null;

        for (int i = 0; i < n; i++) {
            double[][] tempMatrix = new double[n][n];
            for (int j = 0; j < n; j++) {
                System.arraycopy(matrix[j], 0, tempMatrix[j], 0, n);
            }
            for (int j = 0; j < n; j++) {
                tempMatrix[j][i] = matrix[j][n];
            }
            result[i] = determinant(tempMatrix) / determinant;
        }

        return result;
    }

    public static double determinant(double[][] matrix) {
        int n = matrix.length;
        double det = 0;

        if (n == 1) {
            return matrix[0][0];
        } else if (n == 2) {
            return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
        } else {
            for (int j1 = 0; j1 < n; j1++) {
                double[][] tempMatrix = new double[n-1][];
                for (int k = 0; k < (n-1); k++) {
                    tempMatrix[k] = new double[n-1];
                }
                for (int i = 1; i < n; i++) {
                    int j2 = 0;
                    for (int j = 0; j < n; j++) {
                        if (j == j1)
                            continue;
                        tempMatrix[i-1][j2] = matrix[i][j];
                        j2++;
                    }
                }
                det += Math.pow(-1.0, 1.0 + j1 + 1.0) * matrix[0][j1] * determinant(tempMatrix);
            }
        }

        return det;
    }
}
