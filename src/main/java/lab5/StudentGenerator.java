package lab5;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Генерація тестових даних
public class StudentGenerator {

    private static final String[] NAMES = {
            "Roman", "Taras", "Kateryna", "Nazar", "Viktoria",
            "Bohdan", "Alina", "Yaroslav", "Marta", "Denys"
    };

    private static Random random = new Random();

    // Генерація звичайних студентів
    public static List<Student> generateStudents(int count) {

        List<Student> list = new ArrayList<>();

        for (int i = 1; i <= count; i++) {

            String name = NAMES[random.nextInt(NAMES.length)];

            // Трохи інший діапазон оцінок (50–100)
            int grade = 50 + random.nextInt(51);

            Student s = new Student(i, name, grade);

            list.add(s);
        }

        return list;
    }

    // Генерація студентів з поганим hashCode
    public static List<BadStudent> generateBadStudents(int count){

        List<BadStudent> list = new ArrayList<>();

        for(int i = 1; i <= count; i++){

            String name = NAMES[random.nextInt(NAMES.length)];
            int grade = 50 + random.nextInt(51);

            BadStudent s = new BadStudent(i, name, grade);

            list.add(s);
        }

        return list;
    }
}