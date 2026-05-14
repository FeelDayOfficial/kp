package lab8.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

// Клас для логування помилок у файл
public class ErrorHandler {

    // Файл для логів
    private static final String LOG_FILE = "error.log";

    // Метод обробки помилки
    public static void handle(Exception e, String line) {

        // Формування запису логу
        String log = LocalDateTime.now()
                + " | " + e.getClass().getSimpleName()
                + " | " + e.getMessage()
                + " | Record: " + line;

        // try-with-resources гарантує закриття файлу
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(LOG_FILE, true))) {

            writer.write(log);
            writer.newLine();

        } catch (IOException ex) {
            // Критична помилка логування
            System.out.println("Критична помилка логування.");
        }
    }
}