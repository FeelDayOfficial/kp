package lab1;

public class Task3 {

    public static void run() {

        double x1 = 3;
        double y1 = 1;
        double x2 = 7;
        double y2 = 4;

        double distance = Math.sqrt(
                Math.pow(x2 - x1, 2) +
                        Math.pow(y2 - y1, 2)
        );

        System.out.println("\nЗавдання 3");
        System.out.printf("A(%.0f, %.0f)%n", x1, y1);
        System.out.printf("B(%.0f, %.0f)%n", x2, y2);
        System.out.printf("Відстань між точками = %.2f%n", distance);
    }
}