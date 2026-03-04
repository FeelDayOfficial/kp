package lab2;

import java.util.Scanner;

public class Task6 {

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int value;

        System.out.println("Вводьте числа (від’ємне число — для завершення):");

        while (true) {

            while (!scanner.hasNextInt()) {
                System.out.println("Помилка: введіть ціле число.");
                scanner.next();
            }

            value = scanner.nextInt();

            if (value < 0) {
                break;
            }

            System.out.println("Ви ввели: " + value);
        }

        System.out.println("Введення завершено.");
    }
}