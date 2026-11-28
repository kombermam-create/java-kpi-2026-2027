public class ProducerConsumer {

    public static void main(String[] args) throws InterruptedException {
        RingBuffer first = new RingBuffer(10);
        RingBuffer second = new RingBuffer(10);

        for (int i = 1; i <= 5; i++) {
            final int number = i;
            startDaemon(() -> {
                int message = 1;
                while (true) {
                    first.put("Потік № " + number + " згенерував повідомлення " + message++);
                }
            });
        }

        for (int i = 6; i <= 7; i++) {
            final int number = i;
            startDaemon(() -> {
                while (true) {
                    String message = first.take();
                    second.put("Потік № " + number + " переклав повідомлення [" + message + "]");
                }
            });
        }

        for (int i = 1; i <= 100; i++) {
            System.out.println(i + ". " + second.take());
        }
       
    }

    interface Job {
        void run() throws InterruptedException;
    }

    private static void startDaemon(Job job) {
        Thread thread = new Thread(() -> {
            try {
                job.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
}
