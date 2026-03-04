package lab2;

import java.util.Scanner;

public class Task3 {

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int month;

        System.out.print("Введіть номер місяця (1-12): ");
        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
        }
        month = scanner.nextInt();

        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 ->
                    System.out.println("У цьому місяці 31 день.");
            case 4, 6, 9, 11 ->
                    System.out.println("У цьому місяці 30 днів.");
            case 2 ->
                    System.out.println("У цьому місяці 28 або 29 днів.");
            default ->
                    System.out.println("Помилка: неправильний номер місяця.");
        }
    }
}