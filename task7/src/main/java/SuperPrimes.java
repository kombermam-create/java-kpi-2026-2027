import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.stream.IntStream;

// Завдання 8: надпрості числа.
// Надпросте число - просте число, яке і після запису цифр у зворотному порядку теж просте (13 і 31)
public class SuperPrimes {

    // Лямбда: чи є число простим (не ділиться ні на одне число від 2 до кореня з n)
    public static final IntPredicate IS_PRIME =
            n -> n >= 2 && IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0);

    // Лямбда: число, записане цифрами у зворотному порядку (123 -> 321)
    public static final IntUnaryOperator REVERSE =
            n -> Integer.parseInt(new StringBuilder(String.valueOf(n)).reverse().toString());

    // Лямбда: число просте і перевернуте число теж просте
    public static final IntPredicate IS_SUPER_PRIME =
            n -> IS_PRIME.test(n) && IS_PRIME.test(REVERSE.applyAsInt(n));

    // Кількість надпростих чисел серед 1, 2, ..., n
    public static long countSuperPrimes(int n) {
        checkRange(n);
        return IntStream.rangeClosed(1, n)
                .filter(IS_SUPER_PRIME)
                .count();
    }

    // Самі надпрості числа серед 1, 2, ..., n (щоб було видно, що саме порахували)
    public static int[] findSuperPrimes(int n) {
        checkRange(n);
        return IntStream.rangeClosed(1, n)
                .filter(IS_SUPER_PRIME)
                .toArray();
    }

    private static void checkRange(int n) {
        if (n < 1 || n > 1000) {
            throw new IllegalArgumentException("n має бути натуральним числом від 1 до 1000");
        }
    }
}
