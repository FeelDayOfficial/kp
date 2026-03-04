package lab3;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nЛАБОРАТОРНА РОБОТА №3");
            System.out.println("1 - Завдання 1");
            System.out.println("2 - Завдання 2");
            System.out.println("3 - Завдання 3");
            System.out.println("4 - Завдання 4");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть номер завдання: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Помилка! Введіть ціле число.");
                scanner.next();
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> Task1.run();
                case 2 -> Task2.run();
                case 3 -> Task3.run();
                case 4 -> Task4.run();
                case 0 -> System.out.println("Програму завершено.");
                default -> System.out.println("Невірний вибір!");
            }

        } while (choice != 0);

        scanner.close();
    }
}