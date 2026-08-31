import java.util.*;

public class Main {
    public static void main(String[] args) {
        // зчитуємо рядок зі словами
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine(); 
              // розбиваємо рядок на слова по пробілах
        String[] words = line.split("\\s+");

        List<String> result = new ArrayList<>();
        String golosni_litery = "aeiouAEIOU";

        for (String word : words) {
            // перевіряємо тільки латинські літери
            if (word.matches("[a-zA-Z]+")) {

                int golosni = 0;
                int prigolosni = 0;

                for (char c : word.toCharArray()) {
                    if (golosni_litery.indexOf(c) != -1) {
                        golosni++;
                    } else {
                        prigolosni++;
                    }
                }

                        // Якщо кількість голосних дорівнює кількості приголосних
                if (golosni == prigolosni) {
                    result.add(word);
                }
            }
        }

        String[] resultArray = result.toArray(new String[0]);

        // Виводимо результат
        for (String s : resultArray) {
            System.out.println(s);
        }
    }
}