package lab4;

public final class Utils {

    private Utils() {}

    // Узагальнений метод для виводу масиву
    public static <T> void printArray(T[] arr) {
        System.out.println("  Елементи масиву:");
        for (T element : arr) {
            System.out.println("    -> " + element);
        }
    }
}