package lab2;

import java.util.Scanner;

public class Task1 {

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int x;

        System.out.print("Введіть ціле число x: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
        }
        x = scanner.nextInt();

        if (x % 2 == 0) {
            System.out.println("x / 2 = " + (x / 2));
        } else {
            System.out.println("Число не є парним.");
        }
    }
}