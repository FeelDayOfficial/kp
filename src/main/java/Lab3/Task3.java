package Lab3;

import java.util.Arrays;

public class Task3 {

    public static void run() {

        int jagRows = 4;
        int jagBase = 2;

        int[][] jaggedArray = new int[jagRows][];

        for (int i = 0; i < jagRows; i++) {

            int length = jagBase + (i % 3);
            jaggedArray[i] = new int[length];

            for (int j = 0; j < length; j++) {
                jaggedArray[i][j] = (i + 1) * 100 + (j + 1);
            }
        }

        System.out.println("\nЗавдання 3");
        System.out.println("Іррегулярний масив:");

        for (int[] row : jaggedArray) {
            System.out.println(Arrays.toString(row));
        }
    }
}