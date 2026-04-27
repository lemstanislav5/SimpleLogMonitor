package logmonitor;

import java.io.IOException;
import java.nio.file.*;

// Простейший монитор логов

public class SimpleLogMonitor {
    public static void main(String[] args) {
        System.out.println("=== Запуск монитора логов ===\n");

        try {
            // Указываем папку с логами (создаётся в корне проекта)
            Path logDir = Path.get("./logs");

            // Создаём папку если её нет
            if (!Files.exists(logDir)) {
                Files.createDirectories(logDir);
                System.out.println("[OK] Создана папка:" + logDir.toAbsolutePath());

                // Создаем тестовый лог-файл
                createTestLogFile(logDir);
            }

            // Создаем WatchService для отслеживания
            WatchService watchService = FileSystems.getDefault().newWatchService();
            logDir.register(watchService,
                    StandardWatchEventKinds.ENTRY_CREATE,
                    StandardWatchEventKinds.ENTRY_MODIFY);
            System.out.println("[OK] Начат мониторинг папки: " + logDir.toAbsolutePath());
            System.out.println("[INFO] Ожидание изменений...\n");
            System.out.println("---");
            // ОСТАНОВИЛСЯ ЗДЕСЬ
        } catch (IOException e) {


        }


    }
}
