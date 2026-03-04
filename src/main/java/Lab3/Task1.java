package Lab3;

import java.util.Arrays;

public class Task1 {

    public static void run() {

        int n = 11;
        int a = 3;
        int b = 2;
        int index1 = 3;
        int index2 = 10;
        int compressMode = 3; // видалити парні

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = a * i - b;
        }

        System.out.println("\nЗавдання 1");
        System.out.println("Початковий масив: " + Arrays.toString(array));

        int min = array[0];
        int max = array[0];
        int sum = 0;

        for (int value : array) {
            if (value < min) min = value;
            if (value > max) max = value;
            sum += value;
        }

        System.out.println("Мінімальний елемент: " + min);
        System.out.println("Максимальний елемент: " + max);
        System.out.println("Сума елементів: " + sum);

        Arrays.sort(array);

        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;

        System.out.println("Масив після обміну елементів: " + Arrays.toString(array));

        // Стиснення (видалення парних)
        int count = 0;
        for (int value : array) {
            if (value % 2 != 0) count++;
        }

        int[] compressedArray = new int[count];
        int newIndex = 0;

        for (int value : array) {
            if (value % 2 != 0) {
                compressedArray[newIndex++] = value;
            }
        }

        System.out.println("Масив після видалення парних елементів: "
                + Arrays.toString(compressedArray));
    }
}