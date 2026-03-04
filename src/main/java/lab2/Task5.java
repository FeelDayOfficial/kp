package lab2;

import java.util.Scanner;

public class Task5 {

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.print("Введіть n: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
        }
        n = scanner.nextInt();

        if (n < 1) {
            System.out.println("n має бути додатнім числом.");
            return;
        }

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i * i;
        }

        System.out.println("Сума квадратів від 1 до " + n + " = " + sum);
    }
}