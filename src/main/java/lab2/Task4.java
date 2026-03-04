package lab2;

import java.util.Scanner;

public class Task4 {

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int number;

        System.out.print("Введіть число: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
        }
        number = scanner.nextInt();

        String result = (number == 0) ? "нуль" : "не нуль";
        System.out.println("Результат: " + result);
    }
}