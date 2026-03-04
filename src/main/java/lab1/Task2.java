package lab1;

import java.util.Scanner;

public class Task2 {

    public static void run() {

        double R = 8;

        double length = 2 * Math.PI * R;
        double area = Math.PI * R * R;

        System.out.println("\nЗавдання 2");
        System.out.printf("Радіус R = %.2f%n", R);
        System.out.printf("Довжина кола = %.2f%n", length);
        System.out.printf("Площа круга = %.2f%n", area);
    }
}