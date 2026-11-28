import java.lang.reflect.Field;
import java.util.Scanner;


public class ReflectionDemo {

    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in, System.getProperty("stdin.encoding", "UTF-8"));

        // Спосіб 1: рядковий літерал, заміна задана програмно
        String literal = "Hello";
        System.out.println("Літерал до зміни:    " + literal);
        change(literal, "Changed by reflection");
        System.out.println("Літерал після зміни: " + literal);

        // Спосіб 2: рядок і заміна вводяться з клавіатури
        System.out.print("\nВведіть рядок: ");
        String typed = in.nextLine();
        System.out.print("Введіть нове значення: ");
        String replacement = in.nextLine();
        System.out.println("Рядок до зміни:    " + typed);
        change(typed, replacement);
        System.out.println("Рядок після зміни: " + typed);
    }

    private static void change(String target, String newValue) throws Exception {
        Field value = String.class.getDeclaredField("value");
        Field coder = String.class.getDeclaredField("coder");
        value.setAccessible(true);
        coder.setAccessible(true);
        value.set(target, value.get(newValue));
        coder.set(target, coder.get(newValue));
    }
}
