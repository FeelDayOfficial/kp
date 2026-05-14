package lab8.model;

// Модель даних (один запис з файлу)
public class Record {

    // Ідентифікатор запису
    private final String id;

    // Числове значення
    private final int value;

    // Конструктор
    public Record(String id, int value) {
        this.id = id;
        this.value = value;
    }

    // Геттер для ID
    public String getId() {
        return id;
    }

    // Геттер для значення
    public int getValue() {
        return value;
    }
}