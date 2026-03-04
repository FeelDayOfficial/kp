package lab3;

public class Task4 {

    static class StudentRecord {
        String name;
        int grade;

        public StudentRecord(String name, int grade) {
            this.name = name;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return name + " (оцінка: " + grade + ")";
        }
    }

    public static void run() {

        int studentCount = 5;
        int gradeBase = 80;
        int variant = 2;

        StudentRecord[] students = new StudentRecord[studentCount];

        for (int i = 0; i < studentCount; i++) {
            String name = "Студент_" + variant + "_" + i;
            int grade = gradeBase + (i % 5);
            students[i] = new StudentRecord(name, grade);
        }

        System.out.println("\nЗавдання 4");
        System.out.println("Список студентів:");

        for (StudentRecord student : students) {
            System.out.println(student);
        }

        StudentRecord bestStudent = students[0];

        for (StudentRecord student : students) {
            if (student.grade > bestStudent.grade) {
                bestStudent = student;
            }
        }

        System.out.println("Студент з максимальною оцінкою:");
        System.out.println(bestStudent);
    }
}