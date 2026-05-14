package lab8;

import lab8.service.RecordService;

// Головний клас запуску програми
public class Main {

    public static void main(String[] args) {

        // Вхідний файл (CSV)
        String inputFile = "data.csv";

        // Вихідний файл з результатом
        String outputFile = "result.txt";

        // Створення сервісу обробки
        RecordService service = new RecordService();

        // Запуск повного циклу обробки (READ → PARSE → VALIDATE → PROCESS → WRITE)
        service.processFile(inputFile, outputFile);

        System.out.println("Обробка завершена.");
    }
}