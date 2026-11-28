import java.util.concurrent.ThreadLocalRandom;

// Task 1: перевірка, що сума грошей у банку не змінюється після паралельних переказів
public class BankTest {
    private static final int ACCOUNTS = 100;
    private static final int THREADS = 5000;

    public static void main(String[] args) throws InterruptedException {
        Account[] accounts = new Account[ACCOUNTS];
        for (int i = 0; i < ACCOUNTS; i++) {
            accounts[i] = new Account(i, ThreadLocalRandom.current().nextInt(1000, 10000));
        }
        System.out.println("Сума до переказів:    " + total(accounts));

        Bank bank = new Bank();
        Thread[] threads = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            threads[i] = new Thread(() -> {
                ThreadLocalRandom random = ThreadLocalRandom.current();
                Account from = accounts[random.nextInt(ACCOUNTS)];
                Account to = accounts[random.nextInt(ACCOUNTS)];
                bank.transfer(from, to, random.nextInt(1, 5000));
            });
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Сума після переказів: " + total(accounts));
    }

    private static long total(Account[] accounts) {
        long sum = 0;
        for (Account account : accounts) {
            sum += account.getBalance();
        }
        return sum;
    }
}
