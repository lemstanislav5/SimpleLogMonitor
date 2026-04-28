package logmonitor;

import java.io.*;

// Простейший монитор логов

public class SimpleLogMonitor {
    public static void main(String[] args) {
        System.out.println("=== Запуск монитора логов ===\n");

        try {
            // Создаём папку для логов
            File logFolder = new File("./logs");
            if (!logFolder.exists()) {
                logFolder.mkdir();
                System.out.println("Создана папка: " + logFolder.getAbsolutePath());

                // Создаём текстовый файл
                createTestLogFile(logFolder);
            }

            // Отслеживаем изменения
            watchFolder(logFolder);

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Создаём тестовый файл логов
    private static void createTestLogFile(File folder) throws IOException {
        File logFile = new File(folder, "app.log");
        try (FileWriter writer = new FileWriter(logFile)) {
            writer.write("[2026-04-27 10:00:00] INFO Program started\n");
            writer.write("[2026-04-27 10:00:05] WARNING Invalid password\n");
            writer.write("[2026-04-27 10:00:10] ERROR SQL injection\n");
        }
        System.out.println("Создан тестовый лог: " + logFile.getAbsolutePath());
    }

    // Простой способ: каждую секунду проверяем файл
    private static void watchFolder(File folder) {
        File logFile = new File(folder, "app.log");
        long lastSize = 0;
        System.out.println("Слежу за файлом: " + logFile.getAbsolutePath());

        while (true) {
            try {
                long currentSize = logFile.length();

                // Если файл изменился
                if (currentSize > lastSize) {
                    System.out.println("\n[ОБНАРУЖЕНО ИЗМЕНЕНИЕ]");

                    // Читаем только новые строки
                    readNewLines(logFile, lastSize);
                    lastSize = currentSize;
                }

                // Ждем 1 секунду перед следующей проверкой
                Thread.sleep(1000);

            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    // Читаем новые строки из файла
    private static void readNewLines(File file, long lastPosition) {
        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
            raf.seek(lastPosition);
            String line;
            while ((line = raf.readLine()) != null) {
                // Выводим строку
                System.out.println(line);

                // Проверяем опасные слова
                if (line.contains("ERROR") || line.contains("WARNING")) {
                    System.out.println("ВНИМАНИЕ! Обнаружена проблема!");
                }
            }
        } catch (IOException e) {
            System.out.println("Не могу прочитать файл: " + e.getMessage());
        }
    }
}