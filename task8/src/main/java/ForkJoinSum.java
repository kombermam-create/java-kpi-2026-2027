import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

// Middle task (варіант 1): сума елементів масиву через ForkJoin
public class ForkJoinSum {
    private static final int SIZE = 1_000_000;
    private static final int THRESHOLD = 20;

    // Рекурсивна задача: ділить свою частину масиву навпіл, поки не лишиться менше 20 елементів
    static class SumTask extends RecursiveTask<Long> {
        private final int[] array;
        private final int from;
        private final int to;   // не включно

        SumTask(int[] array, int from, int to) {
            this.array = array;
            this.from = from;
            this.to = to;
        }

        @Override
        protected Long compute() {
            if (to - from < THRESHOLD) {
                long sum = 0;
                for (int i = from; i < to; i++) {
                    sum += array[i];
                }
                return sum;
            }
            int middle = (from + to) / 2;
            SumTask left = new SumTask(array, from, middle);
            SumTask right = new SumTask(array, middle, to);
            left.fork();                          // ліва половина - в інший потік
            return right.compute() + left.join(); // праву рахуємо самі
        }
    }

    public static void main(String[] args) {
        int[] array = new int[SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            array[i] = random.nextInt(101);   // від 0 до 100
        }

        long sum = ForkJoinPool.commonPool().invoke(new SumTask(array, 0, SIZE));

        // перевірка звичайним циклом
        long check = 0;
        for (int value : array) {
            check += value;
        }
        System.out.println("ForkJoin сума: " + sum);
        System.out.println("Перевірка:     " + check);
    }
}
