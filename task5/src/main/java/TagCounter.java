import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Завдання 4: підрахунок частоти тегів на сторінці
public class TagCounter {
    // Відкриваючий тег: "<" і одразу назва з букв/цифр. Закриваючі </p> і коментарі <!-- не підходять
    private static final Pattern TAG = Pattern.compile("<([a-zA-Z][a-zA-Z0-9]*)");

    public static String loadPage(String url) throws IOException {
        StringBuilder page = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(URI.create(url).toURL().openStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                page.append(line).append('\n');
            }
        }
        return page.toString();
    }

    // TreeMap сам тримає ключі (назви тегів) у лексикографічному порядку
    public static Map<String, Integer> countTags(String html) {
        Map<String, Integer> counts = new TreeMap<>();
        Matcher matcher = TAG.matcher(html);
        while (matcher.find()) {
            String tag = matcher.group(1).toLowerCase();
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }
        return counts;
    }

    // Сортування за частотою. Сортування стабільне, тому при однаковій частоті лишається порядок за назвою
    public static List<Map.Entry<String, Integer>> sortByFrequency(Map<String, Integer> counts) {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(counts.entrySet());
        list.sort(Map.Entry.comparingByValue());
        return list;
    }
}
