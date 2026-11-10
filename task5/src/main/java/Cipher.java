import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

// Завдання 3: шифрування і дешифрування через потоки-фільтри
public class Cipher {

    // Записує текст у файл, а EncryptWriter по дорозі шифрує кожен символ
    public static void encrypt(String text, char key, String fileName) throws IOException {
        try (Writer writer = new EncryptWriter(new FileWriter(fileName, StandardCharsets.UTF_8), key)) {
            writer.write(text);
        }
    }

    // Читає файл, а DecryptReader по дорозі розшифровує кожен символ
    public static String decrypt(String fileName, char key) throws IOException {
        StringBuilder result = new StringBuilder();
        try (Reader reader = new DecryptReader(new FileReader(fileName, StandardCharsets.UTF_8), key)) {
            int c;
            while ((c = reader.read()) != -1) {
                result.append((char) c);
            }
        }
        return result.toString();
    }
}
