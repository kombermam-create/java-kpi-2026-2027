import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("\nВведіть натуральне число n (1..1000) або 0 для виходу: ");
            try {
                int n = Integer.parseInt(in.nextLine().trim());
                if (n == 0) {
                    return;
                }
                long count = SuperPrimes.countSuperPrimes(n);
                int[] numbers = SuperPrimes.findSuperPrimes(n);
                System.out.println("Кількість надпростих чисел від 1 до " + n + ": " + count);
                System.out.println("Це числа: " + Arrays.toString(numbers));
            } catch (NumberFormatException e) {
                System.out.println("Помилка: потрібно ввести ціле число");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }
}
