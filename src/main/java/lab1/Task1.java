package lab1;

import java.util.Scanner;

public class Task1 {

    public static void run() {

        Scanner scan = new Scanner(System.in);

        double x = 2.5;
        double y = 1.5;

        double A = (x * x + y * y) / (x + y);

        System.out.println("\nЗавдання 1");
        System.out.printf("x = %.2f, y = %.2f%n", x, y);
        System.out.printf("A = (x^2 + y^2) / (x + y) = %.2f%n", A);
    }
}