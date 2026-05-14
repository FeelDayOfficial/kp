package lab5;

import java.util.*;

// Головний клас програми (меню/запуск)
public class MainMenu {

    public static void main(String[] args) {

        System.out.println("===== JAVA COLLECTIONS LAB =====");

        int numberOfStudents = 45;

        // Генерація списку студентів
        List<Student> students =
                StudentGenerator.generateStudents(numberOfStudents);

        System.out.println("\nGenerated students:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Сортування за grade (Comparable)
        System.out.println("\nSorting by grade (Comparable)");
        Collections.sort(students);
        for (Student s : students) {
            System.out.println(s);
        }

        // Сортування за id (Comparator)
        System.out.println("\nSorting by id (Comparator)");
        students.sort(new StudentIdComparator());
        for (Student s : students) {
            System.out.println(s);
        }

        // HashSet
        System.out.println("\nTesting HashSet");
        Set<Student> studentSet = new HashSet<>();
        studentSet.addAll(students);
        System.out.println("HashSet size = " + studentSet.size());

        // HashMap
        System.out.println("\nTesting HashMap");
        Map<Integer, Student> studentMap = new HashMap<>();

        for (Student s : students) {
            studentMap.put(s.getId(), s);
        }

        System.out.println("HashMap size = " + studentMap.size());

        // Пошук елемента
        int searchId = 15;
        System.out.println("\nSearching student with id = " + searchId);
        System.out.println("Result: " + studentMap.get(searchId));

        // Тест продуктивності
        System.out.println("\nPerformance test HashMap");
        performanceTest(45);
        performanceTest(500);
        performanceTest(5000);

        // Тест колізій
        System.out.println("\nCollision experiment");
        collisionTest(45);
        collisionTest(500);
        collisionTest(5000);
    }

    // Вимірювання швидкості доступу
    private static void performanceTest(int size){

        Map<Integer,Student> map = new HashMap<>();

        List<Student> students =
                StudentGenerator.generateStudents(size);

        for(Student s : students){
            map.put(s.getId(),s);
        }

        long start = System.nanoTime();
        map.get(size/2);
        long end = System.nanoTime();

        System.out.println("Size = " + size +
                " search time = " + (end-start) + " ns");
    }

    // Тест з колізіями
    private static void collisionTest(int size){

        Map<Integer,BadStudent> map = new HashMap<>();

        List<BadStudent> students =
                StudentGenerator.generateBadStudents(size);

        for(BadStudent s : students){
            map.put(s.getId(),s);
        }

        long start = System.nanoTime();
        map.get(size/2);
        long end = System.nanoTime();

        System.out.println("Collision size = " + size +
                " search time = " + (end-start) + " ns");
    }
}