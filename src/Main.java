public class Main {
    public static void main(String[] args) {
        // Использование логгера (DRY)
        Logger.logError("Критическая ошибка");
        Logger.logInfo("Программа запущена");

        // Работа с базой данных (DRY)
        DatabaseService.connect();
        LoggingService.log("Данные загружены");

        // Обработка чисел (KISS)
        printPositiveNumbers(new int[]{1, -2, 3, 0, 5});

        System.out.println("10 / 2 = " + divide(10, 2));
        System.out.println("10 / 0 = " + divide(10, 0));

        // Работа с пользователем (YAGNI\только нужные методы)
        User user = new User("Нургуль");
        user.saveToDatabase();

        // Чтение файла, простой вариант
        FileReader reader = new FileReader();
        System.out.println("Файл: " + reader.readFile("data.txt"));

        ReportGenerator generator = new ReportGenerator();
        generator.generateReport();
    }

    // Простая обработка чисел (KISS)
    public static void printPositiveNumbers(int[] numbers) {
        if (numbers == null) return;
        for (int num : numbers) {
            if (num > 0) System.out.println("Положительное: " + num);
        }
    }

    public static int divide(int a, int b) {
        return b == 0 ? 0 : a / b;
    }
}

// Логгер с переиспользуемым кодом (DRY)
class Logger {
    private static void log(String level, String message) {
        System.out.println(level + ": " + message);
    }

    public static void logError(String message) {
        log("ERROR", message);
    }

    public static void logInfo(String message) {
        log("INFO", message);
    }
}

// Общие настройки (DRY)
class Config {
    public static final String DB_URL = "jdbc:sqlite:/путь/к/файлу.db";
}

class DatabaseService {
    public static void connect() {
        System.out.println("Подключено к базе: " + Config.DB_URL);
    }
}

class LoggingService {
    public static void log(String message) {
        System.out.println("LOG: " + message);
    }
}

// Пользователь (YAGNI \только нужная функциональность)
class User {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    public void saveToDatabase() {
        System.out.println("Сохранен пользователь: " + name);
    }
}

// Чтение файлов, минимальная реализация
class FileReader {
    public String readFile(String path) {
        return "Содержимое файла " + path;
    }
}

// Генератор отчетов, только нужный формат
class ReportGenerator {
    public void generateReport() {
        System.out.println("pdf отчет сгенерирован");
    }
}