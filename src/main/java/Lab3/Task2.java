package lab3;

import java.util.Arrays;

public class Task2 {

    public static void run() {

        int rows = 3;
        int cols = 6;
        int row1 = 0;
        int row2 = 2;
        int col1 = 2;
        int col2 = 4;

        int[][] matrix = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = (i + 1) * 10 + (j + 1);
            }
        }

        System.out.println("\nЗавдання 2");
        System.out.println("Початкова матриця:");
        printMatrix(matrix);

        int[] tempRow = matrix[row1];
        matrix[row1] = matrix[row2];
        matrix[row2] = tempRow;

        System.out.println("Матриця після обміну рядків:");
        printMatrix(matrix);

        for (int i = 0; i < rows; i++) {
            int temp = matrix[i][col1];
            matrix[i][col1] = matrix[i][col2];
            matrix[i][col2] = temp;
        }

        System.out.println("Матриця після обміну стовпців:");
        printMatrix(matrix);
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
    }
}