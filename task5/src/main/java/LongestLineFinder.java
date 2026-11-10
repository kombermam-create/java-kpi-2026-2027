import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

// Завдання 1: знаходить у файлі рядок з найбільшою кількістю слів
public class LongestLineFinder {

    public static String findLineWithMostWords(String fileName) throws IOException {
        String bestLine = "";
        int bestCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int count = countWords(line);
                if (count > bestCount) {
                    bestCount = count;
                    bestLine = line;
                }
            }
        }
        return bestLine;
    }

    // Слова відокремлені одним або кількома пробілами (\\s+)
    public static int countWords(String line) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        return trimmed.split("\\s+").length;
    }
}
