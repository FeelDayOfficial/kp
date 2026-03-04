package lab4;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Лабораторна робота №4 ===");
        System.out.println("Тема: Узагальнені типи (Варіант 11)\n");

        demoBox();
        demoPair();
        demoGenericMethod();
        demoNumericStats();
        demoWildcards();
        demoErasure();

        System.out.println("\nРобота завершена успішно.");
    }

    private static void demoBox() {
        System.out.println("1. Клас Box<T>");

        Box<Double> box = new Box<>();
        box.setValue(15.75);

        System.out.println("  " + box);
        System.out.println("  Отримане значення: " + box.getValue());

        // box.setValue("текст"); // помилка компіляції
        System.out.println();
    }

    private static void demoPair() {
        System.out.println("2. Клас Pair<K,V>");

        Pair<Integer, Long> pair = new Pair<>(11, 2025L);

        System.out.println("  Створена пара: " + pair);
        System.out.println("  Перший елемент: " + pair.getFirst());
        System.out.println("  Другий елемент: " + pair.getSecond());
        System.out.println();
    }

    private static void demoGenericMethod() {
        System.out.println("3. Узагальнений метод printArray");

        Double[] numbers = {2.5, 7.8, 1.2, 9.0};
        Utils.printArray(numbers);

        System.out.println();
    }

    private static void demoNumericStats() {
        System.out.println("4. Клас NumericStats<T extends Number>");

        List<Long> data = Arrays.asList(10L, 50L, 30L, 90L);
        NumericStats<Long> stats = new NumericStats<>(data);

        System.out.println("  Дані: " + data);
        System.out.println("  Сума: " + stats.calculateSum());
        System.out.println("  Середнє значення: " + stats.calculateAverage());
        System.out.println("  Максимум: " + stats.getMax());
        System.out.println();
    }

    private static void demoWildcards() {
        System.out.println("5. Wildcard-типи");

        List<Integer> list = Arrays.asList(5, 10, 15);
        WildcardDemo.showAnyList(list);
        System.out.println();

        WildcardDemo.showNumbers(list);
        System.out.println();

        List<Number> target = new ArrayList<>();
        WildcardDemo.insertIntegers(target);
        System.out.println();
    }

    private static void demoErasure() {
        System.out.println("6. Механізм стирання типів");
        ErasureDemo.demonstrate();
    }
}