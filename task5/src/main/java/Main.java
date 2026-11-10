import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // stdin.encoding - кодування консолі, без нього кирилиця з клавіатури читається неправильно
        Scanner in = new Scanner(System.in, System.getProperty("stdin.encoding", "UTF-8"));
        while (true) {
            System.out.println("\n===== Лабораторна 5: I/O Streams =====");
            System.out.println("1 - Рядок з найбільшою кількістю слів у файлі");
            System.out.println("2 - Фігури: збереження і читання з файлу");
            System.out.println("3 - Шифрування і дешифрування тексту");
            System.out.println("4 - Частота тегів на сторінці за URL");
            System.out.println("0 - Вихід");
            System.out.print("Ваш вибір: ");
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> longestLine(in);
                case "2" -> new ShapeController(in).run();
                case "3" -> cipher(in);
                case "4" -> tags(in);
                case "0" -> {
                    return;
                }
                default -> System.out.println("Немає такого пункту меню");
            }
        }
    }

    private static String readOrDefault(Scanner in, String prompt, String defaultValue) {
        System.out.print(prompt + " (Enter = " + defaultValue + "): ");
        String value = in.nextLine().trim();
        return value.isEmpty() ? defaultValue : value;
    }

    private static void longestLine(Scanner in) {
        String fileName = readOrDefault(in, "Введіть шлях до файлу", "text.txt");
        try {
            String line = LongestLineFinder.findLineWithMostWords(fileName);
            System.out.println("Рядок з найбільшою кількістю слів ("
                    + LongestLineFinder.countWords(line) + "):");
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    private static void cipher(Scanner in) {
        System.out.print("Введіть текст: ");
        String text = in.nextLine();
        System.out.print("Введіть ключовий символ: ");
        String keyLine = in.nextLine();
        if (keyLine.isEmpty()) {
            System.out.println("Помилка: ключ не може бути порожнім");
            return;
        }
        char key = keyLine.charAt(0);
        String fileName = readOrDefault(in, "Файл для зашифрованого тексту", "secret.txt");
        try {
            Cipher.encrypt(text, key, fileName);
            String encrypted = Files.readString(Path.of(fileName), StandardCharsets.UTF_8);
            System.out.println("Ключ '" + key + "' має код " + (int) key);
            System.out.println("Зашифровано у файл " + fileName + ": " + encrypted);
            System.out.println("Розшифровано з файлу: " + Cipher.decrypt(fileName, key));
        } catch (IOException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }

    private static void tags(Scanner in) {
        String url = readOrDefault(in, "Введіть URL", "https://www.iana.org/help/example-domains");
        try {
            Map<String, Integer> counts = TagCounter.countTags(TagCounter.loadPage(url));

            System.out.println("\na) Теги в лексикографічному порядку:");
            for (Map.Entry<String, Integer> entry : counts.entrySet()) {
                System.out.println(entry.getKey() + " - " + entry.getValue());
            }

            System.out.println("\nb) Теги в порядку зростання частоти:");
            for (Map.Entry<String, Integer> entry : TagCounter.sortByFrequency(counts)) {
                System.out.println(entry.getKey() + " - " + entry.getValue());
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не вдалося завантажити сторінку: " + e.getMessage());
        }
    }
}
