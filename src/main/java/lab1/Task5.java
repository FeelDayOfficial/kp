package lab1;

public class Task5 {

    public static void run() {

        int N = 5317;
        int original = N;
        int sum = 0;

        while (N > 0) {
            sum += N % 10;
            N /= 10;
        }

        System.out.println("\nЗавдання 5");
        System.out.println("Число N = " + original);
        System.out.println("Сума цифр = " + sum);
    }
}