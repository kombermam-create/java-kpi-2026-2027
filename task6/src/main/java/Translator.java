import java.util.HashMap;

// Simple Task: перекладач з англійської на українську
public class Translator {
    // Ключ - англійське слово, значення - український переклад
    private final HashMap<String, String> dictionary = new HashMap<>();

    public void addWord(String english, String ukrainian) {
        String en = english.trim().toLowerCase();
        String ua = ukrainian.trim().toLowerCase();
        if (!en.matches("[a-z']+")) {
            throw new IllegalArgumentException("англійське слово має складатися тільки з латинських літер");
        }
        if (ua.isEmpty()) {
            throw new IllegalArgumentException("переклад не може бути порожнім");
        }
        dictionary.put(en, ua);
    }

    // Розбиваємо фразу на слова і кожне шукаємо в словнику.
    // Невідоме слово лишаємо як є, але в квадратних дужках
    public String translate(String phrase) {
        StringBuilder result = new StringBuilder();
        for (String word : phrase.toLowerCase().split("[^a-z']+")) {
            if (word.isEmpty()) {
                continue;
            }
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(dictionary.getOrDefault(word, "[" + word + "]"));
        }
        return result.toString();
    }

    public HashMap<String, String> getDictionary() {
        return dictionary;
    }
}
