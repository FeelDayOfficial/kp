package lab4;

import java.util.List;

public final class WildcardDemo {

    private WildcardDemo() {}

    // Невідомий тип
    public static void showAnyList(List<?> list) {
        System.out.println("  Демонстрація List<?>:");
        for (Object obj : list) {
            System.out.println("    " + obj);
        }
    }

    // Верхня межа
    public static void showNumbers(List<? extends Integer> list) {
        System.out.println("  List<? extends Integer> (читання дозволено):");
        for (Integer i : list) {
            System.out.println("    число: " + i);
        }
    }

    // Нижня межа
    public static void insertIntegers(List<? super Integer> list) {
        System.out.println("  List<? super Integer> (можна додавати):");
        list.add(100);
        list.add(200);

        for (Object o : list) {
            System.out.println("    " + o);
        }
    }
}