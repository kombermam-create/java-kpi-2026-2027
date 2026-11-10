import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {
        // stdin.encoding - кодування консолі, без нього кирилиця з клавіатури читається неправильно
        Scanner in = new Scanner(System.in, System.getProperty("stdin.encoding", "UTF-8"));
        Translator translator = new Translator();
        fillDictionary(translator);
        while (true) {
            System.out.println("\n===== Лабораторна 6: Перекладач =====");
            System.out.println("1 - Перекласти фразу");
            System.out.println("2 - Додати пару слів");
            System.out.println("3 - Показати словник");
            System.out.println("0 - Вихід");
            System.out.print("Ваш вибір: ");
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    System.out.print("Введіть фразу англійською: ");
                    String phrase = in.nextLine();
                    System.out.println("Переклад: " + translator.translate(phrase));
                }
                case "2" -> {
                    System.out.print("Англійське слово: ");
                    String english = in.nextLine();
                    System.out.print("Український переклад: ");
                    String ukrainian = in.nextLine();
                    try {
                        translator.addWord(english, ukrainian);
                        System.out.println("Додано: " + english.trim() + " - " + ukrainian.trim());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Помилка: " + e.getMessage());
                    }
                }
                case "3" -> {
                    // TreeMap - тільки щоб вивести слова за алфавітом, сам словник це HashMap
                    for (Map.Entry<String, String> entry : new TreeMap<>(translator.getDictionary()).entrySet()) {
                        System.out.println(entry.getKey() + " - " + entry.getValue());
                    }
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Немає такого пункту меню");
            }
        }
    }

    private static void fillDictionary(Translator translator) {
        translator.addWord("i", "я");
        translator.addWord("you", "ти");
        translator.addWord("we", "ми");
        translator.addWord("love", "люблю");
        translator.addWord("like", "подобається");
        translator.addWord("have", "маю");
        translator.addWord("my", "мій");
        translator.addWord("big", "великий");
        translator.addWord("small", "маленький");
        translator.addWord("dog", "собака");
        translator.addWord("cat", "кіт");
        translator.addWord("and", "і");
        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("good", "добрий");
        translator.addWord("morning", "ранок");
        translator.addWord("java", "джава");
        translator.addWord("is", "є");
        translator.addWord("cool", "крута");
        translator.addWord("student", "студент");
        translator.addWord("study", "вчимо");
        translator.addWord("programming", "програмування");
    }
}
