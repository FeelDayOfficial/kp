package lab8.service;

import lab8.exception.InvalidIdException;
import lab8.exception.InvalidRecordException;
import lab8.model.Record;
import lab8.util.ErrorHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

// Сервіс, який реалізує повний pipeline обробки файлу
public class RecordService {

    // Множина для збереження унікальних ID
    private final Set<String> uniqueIds = new HashSet<>();

    // Лічильник дублікатів
    private int duplicateCount = 0;

    // Головний метод обробки файлу
    // READ → PARSE → VALIDATE → PROCESS → WRITE
    public void processFile(String inputPath, String outputPath) {

        List<String> lines;

        // ================= READ =================
        try {
            // Зчитування всіх рядків файлу (NIO)
            lines = Files.readAllLines(Path.of(inputPath));
        } catch (IOException e) {
            // Обробка помилки читання
            System.out.println("Помилка читання файлу.");
            return;
        }

        // ================= PIPELINE =================
        for (String line : lines) {

            // Пропуск пустих рядків
            if (line.isBlank()) continue;

            try {
                // PARSE + VALIDATE
                Record record = parseRecord(line);

                // PROCESS
                process(record);

            } catch (NumberFormatException e) {
                // Помилка перетворення числа
                ErrorHandler.handle(e, line);

            } catch (InvalidIdException | InvalidRecordException e) {
                // Логічні помилки
                ErrorHandler.handle(e, line);
            }
        }

        // ================= WRITE =================
        writeResult(outputPath);
    }

    // Метод парсингу та валідації запису
    // throws передає відповідальність вище
    private Record parseRecord(String line)
            throws InvalidIdException, InvalidRecordException {

        // Розбиття CSV рядка
        String[] parts = line.split(";");

        // Перевірка кількості полів
        if (parts.length != 2) {
            throw new InvalidRecordException("Неповний або некоректний запис");
        }

        String id = parts[0];
        String valueStr = parts[1];

        // VALIDATE: ID не повинен бути пустим
        if (id == null || id.isBlank()) {
            throw new InvalidIdException("Порожній ID");
        }

        // PARSE: перетворення рядка в число
        int value = Integer.parseInt(valueStr);

        // Створення об'єкта моделі
        return new Record(id, value);
    }

    // Метод обробки (підрахунок унікальних та дублікатів)
    private void process(Record record) {

        if (uniqueIds.contains(record.getId())) {
            // Якщо ID вже існує → це дублікат
            duplicateCount++;
        } else {
            // Інакше додаємо як унікальний
            uniqueIds.add(record.getId());
        }
    }

    // Метод запису результату у файл
    private void writeResult(String outputPath) {

        List<String> result = new ArrayList<>();

        result.add("Унікальні ID: " + uniqueIds.size());
        result.add("Дублікати: " + duplicateCount);

        try {
            // Запис результату (NIO)
            Files.write(Path.of(outputPath), result);
        } catch (IOException e) {
            System.out.println("Помилка запису результату.");
        }
    }
}