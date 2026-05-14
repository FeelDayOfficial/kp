package lab6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {

        // Створення списку ноутбуків
        ArrayList<Laptop> laptops = new ArrayList<>();
        laptops.add(new Laptop(1, "Dell", 16));
        laptops.add(new Laptop(2, "HP", 4));
        laptops.add(new Laptop(3, "Lenovo", 8));
        laptops.add(new Laptop(4, "Asus", 32));

        System.out.println("=== INITIAL LIST ===");
        laptops.forEach(System.out::println);

        // Анонімний клас
        System.out.println("\n=== ANONYMOUS CLASS ===");
        Printer<Laptop> printerAnon = new Printer<Laptop>() {
            @Override
            public void print(Laptop l) {
                System.out.println("Anon -> " + l.getBrand());
            }
        };
        laptops.forEach(printerAnon::print);

        // Lambda
        System.out.println("\n=== LAMBDA ===");
        Printer<Laptop> printerLambda =
                l -> System.out.println("Lambda -> " + l.getBrand());
        laptops.forEach(printerLambda::print);

        // Сортування за RAM
        System.out.println("\n=== SORT BY RAM ===");
        laptops.sort(Comparator.comparingInt(Laptop::getRam));
        laptops.forEach(System.out::println);

        // Видалення (ram < 8)
        System.out.println("\n=== FILTER (ram < 8 removed) ===");
        laptops.removeIf(l -> l.getRam() < 8);
        laptops.forEach(System.out::println);

        // Predicate
        Predicate<Laptop> bigRam = l -> l.getRam() >= 16;

        // Function
        Function<Laptop, Integer> getRam = Laptop::getRam;

        System.out.println("\n=== FUNCTION + PREDICATE ===");
        laptops.forEach(l ->
                System.out.println(l.getBrand() + " -> " + getRam.apply(l))
        );

        // Consumer
        Consumer<Laptop> printer = l ->
                System.out.println("Consumer: " + l);

        System.out.println("\n=== CONSUMER ===");
        laptops.forEach(printer);

        // Supplier
        Supplier<Laptop> defaultLaptop =
                () -> new Laptop(0, "Default", 8);

        System.out.println("\n=== SUPPLIER ===");
        System.out.println(defaultLaptop.get());

        // Method reference
        System.out.println("\n=== METHOD REFERENCE ===");
        laptops.forEach(System.out::println);
    }
}