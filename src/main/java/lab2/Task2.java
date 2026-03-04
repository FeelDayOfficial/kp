package lab2;

import java.util.Scanner;

public class Task2 {

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int age;

        System.out.print("Введіть вік: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
        }
        age = scanner.nextInt();

        if (age >= 18) {
            System.out.println("Особа є повнолітньою.");
        } else if (age >= 0) {
            System.out.println("Особа не є повнолітньою.");
        } else {
            System.out.println("Помилка: вік не може бути від’ємним.");
        }
    }
}