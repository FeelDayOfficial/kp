package lab7;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // створення колекції телефонів
        List<Phone> phones = new ArrayList<>();

        phones.add(new Phone(1, "iPhone 13", 128));
        phones.add(new Phone(2, "Samsung S22", 256));
        phones.add(new Phone(3, "Xiaomi Redmi", 64));
        phones.add(new Phone(4, "OnePlus 10", 512));
        phones.add(new Phone(5, "Nokia Basic", 32));
        phones.add(new Phone(6, "Google Pixel", 128));

        System.out.println("=== Початковий список телефонів ===");
        phones.forEach(System.out::println);

        // -------------------------------
        // 1. FILTER (storage >= 128)
        // -------------------------------
        System.out.println("\n=== Фільтрація (storage >= 128) ===");

        List<Phone> filteredPhones = phones.stream()
                .filter(p -> p.getStorage() >= 128)
                .collect(Collectors.toList());

        filteredPhones.forEach(System.out::println);

        // 2. MAP (model)
        System.out.println("\n=== Map: моделі телефонів ===");

        List<String> models = phones.stream()
                .map(Phone::getModel)
                .toList();

        models.forEach(System.out::println);

        // 3. SORTED (storage ↑)
        System.out.println("\n=== Сортування за storage ↑ ===");

        phones.stream()
                .sorted((p1, p2) -> Integer.compare(p1.getStorage(), p2.getStorage()))
                .forEach(System.out::println);

        // 4. АГРЕГАЦІЯ (sum)
        System.out.println("\n=== Агрегація: сума storage ===");

        int sumStorage = phones.stream()
                .mapToInt(Phone::getStorage)
                .sum();

        System.out.println("Сума storage = " + sumStorage);

        // 5. ЛОГІЧНА ПЕРЕВІРКА
        System.out.println("\n=== noneMatch: storage < 16 ===");

        boolean result = phones.stream()
                .noneMatch(p -> p.getStorage() < 16);

        System.out.println("Результат: " + result);

        // 6. ВИПРАВЛЕННЯ ПОМИЛОК (з методички)

        System.out.println("\n=== Виправлення помилок ===");

        // average() працює тільки з IntStream
        double avg = phones.stream()
                .mapToInt(Phone::getStorage)
                .average()
                .orElse(0);

        System.out.println("Середнє storage = " + avg);

        // filter без return (виправлено)
        List<Phone> correctedFilter = phones.stream()
                .filter(p -> p.getStorage() >= 128)
                .toList();

        System.out.println("Виправлений filter:");
        correctedFilter.forEach(System.out::println);

        // sum через змінну в lambda (не можна)
        int correctSum = phones.stream()
                .mapToInt(Phone::getStorage)
                .sum();

        System.out.println("Сума (виправлено) = " + correctSum);
    }
}