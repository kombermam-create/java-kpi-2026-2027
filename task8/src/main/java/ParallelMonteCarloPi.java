import java.util.Locale;
import java.util.SplittableRandom;

public class ParallelMonteCarloPi {
    private static final long ITERATIONS = 1_000_000_000L;
    private static final long SEED = 42;

    public static void main(String[] args) throws InterruptedException {
        int threadCount = args.length > 0 ? Integer.parseInt(args[0]) : 4;

        long[] inside = new long[threadCount];  
        Thread[] threads = new Thread[threadCount];
        long perThread = ITERATIONS / threadCount;

        long start = System.nanoTime();
        for (int i = 0; i < threadCount; i++) {
            final int index = i;
            final long count = (i == threadCount - 1) ? ITERATIONS - perThread * (threadCount - 1) : perThread;
            threads[i] = new Thread(() -> {
                SplittableRandom random = new SplittableRandom(SEED + index);
                long hits = 0;
                for (long j = 0; j < count; j++) {
                    double x = random.nextDouble();
                    double y = random.nextDouble();
                    if (x * x + y * y <= 1) {
                        hits++;
                    }
                }
                inside[index] = hits;
            });
            threads[i].start();
        }

        long totalInside = 0;
        for (int i = 0; i < threadCount; i++) {
            threads[i].join();
            totalInside += inside[i];
        }
        double timeMs = (System.nanoTime() - start) / 1_000_000.0;

        double pi = 4.0 * totalInside / ITERATIONS;
        System.out.printf(Locale.US, "PI is %.5f%n", pi);
        System.out.println("THREADS " + threadCount);
        System.out.printf(Locale.US, "ITERATIONS %,d%n", ITERATIONS);
        System.out.printf(Locale.US, "TIME %.2fms%n", timeMs);
    }
}
