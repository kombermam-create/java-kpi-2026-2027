import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger log = LogManager.getLogger(Main.class);
    private static ResourceBundle messages = ResourceBundle.getBundle("location.messages", Locale.forLanguageTag("uk"));

    public static void main(String[] args) {
        log.info("Програма запущена");

        Scanner in = new Scanner(System.in, System.getProperty("stdin.encoding", "UTF-8"));
        while (true) {
            System.out.println("\n" + text("menu.title"));
            System.out.println("1 - " + text("menu.cipher"));
            System.out.println("2 - " + text("menu.language"));
            System.out.println("0 - " + text("menu.exit"));
            System.out.print(text("menu.choice"));
            String choice = in.nextLine().trim();
            log.info("Вибрано пункт меню: " + choice);
            switch (choice) {
                case "1" -> cipher(in);
                case "2" -> chooseLanguage(in);
                case "0" -> {
                    log.info("Програма завершена");
                    return;
                }
                default -> {
                    System.out.println(text("menu.invalid"));
                    log.warn("Невірний пункт меню: " + choice);
                }
            }
        }
    }

    private static String text(String key) {
        return messages.getString(key);
    }

    private static void chooseLanguage(Scanner in) {
        System.out.println("1 - Українська");
        System.out.println("2 - English");
        System.out.print(text("menu.choice"));
        String choice = in.nextLine().trim();
        switch (choice) {
            case "1" -> messages = ResourceBundle.getBundle("location.messages", Locale.forLanguageTag("uk"));
            case "2" -> messages = ResourceBundle.getBundle("location.messages", Locale.ENGLISH);
            default -> {
                System.out.println(text("menu.invalid"));
                log.warn("Невірний вибір мови: " + choice);
                return;
            }
        }
        log.info("Мову змінено на " + messages.getLocale());
    }

    private static void cipher(Scanner in) {
        System.out.print(text("cipher.text"));
        String plain = in.nextLine();
        System.out.print(text("cipher.key"));
        String keyLine = in.nextLine();
        if (keyLine.isEmpty()) {
            System.out.println(text("cipher.emptyKey"));
            log.warn("Порожній ключ шифрування");
            return;
        }
        char key = keyLine.charAt(0);
        System.out.print(text("cipher.file"));
        String fileName = in.nextLine().trim();
        if (fileName.isEmpty()) {
            fileName = "secret.txt";
        }
        try {
            Cipher.encrypt(plain, key, fileName);
            log.debug("Зашифровано символів: " + plain.length());   // відсіється рівнем реєстратора
            log.info("Текст зашифровано у файл " + fileName);
            String encrypted = Files.readString(Path.of(fileName), StandardCharsets.UTF_8);
            System.out.println(text("cipher.encrypted") + encrypted);
            System.out.println(text("cipher.decrypted") + Cipher.decrypt(fileName, key));
            log.info("Текст розшифровано з файлу " + fileName);
        } catch (IOException e) {
            System.out.println(text("cipher.error"));
            log.error("Помилка роботи з файлом " + fileName, e);
        }
    }
}
