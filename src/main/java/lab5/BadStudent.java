package lab5;

// Клас для створення колізій у HashMap
public class BadStudent extends Student {

    public BadStudent(int id, String name, int grade) {
        super(id, name, grade);
    }

    // Всі значення однакові → колізії
    @Override
    public int hashCode() {
        return 1;
    }
}