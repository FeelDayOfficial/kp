package lab1;

public class Task4 {

    public static void run() {

        int a = 2;

        int result = a * a;      // a^2
        result = result * result; // a^4
        result = result * result; // a^8

        System.out.println("\nЗавдання 4");
        System.out.println("a = " + a);
        System.out.println("a^8 = " + result);
    }
}