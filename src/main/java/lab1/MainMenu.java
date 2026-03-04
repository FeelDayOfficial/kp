package lab1;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 – Завдання 1");
            System.out.println("2 – Завдання 2");
            System.out.println("3 – Завдання 3");
            System.out.println("4 – Завдання 4");
            System.out.println("5 – Завдання 5");
            System.out.println("0 – Завершити програму");
            System.out.print("Оберіть пункт меню: ");

            if (!scan.hasNextInt()) {
                System.out.println("Помилка! Введіть ціле число.");
                scan.next();
                continue;
            }

            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    Task1.run();
                    break;
                case 2:
                    Task2.run();
                    break;
                case 3:
                    Task3.run();
                    break;
                case 4:
                    Task4.run();
                    break;
                case 5:
                    Task5.run();
                    break;
                case 0:
                    System.out.println("Програму завершено.");
                    scan.close();
                    return;
                default:
                    System.out.println("Неправильний вибір. Спробуйте ще раз.");
            }
        }
    }
}