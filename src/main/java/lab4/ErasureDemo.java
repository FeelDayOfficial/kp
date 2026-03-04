package lab4;

import java.util.ArrayList;
import java.util.List;

public final class ErasureDemo {

    public static void demonstrate() {

        List<String> textList = new ArrayList<>();
        List<Double> numberList = new ArrayList<>();

        System.out.println("  Перевірка стирання типів:");
        System.out.println("    Клас textList: " + textList.getClass().getName());
        System.out.println("    Клас numberList: " + numberList.getClass().getName());
        System.out.println("    Рівність класів: " +
                (textList.getClass() == numberList.getClass()));

        // if (textList instanceof List<String>) {} // помилка компіляції
    }
}