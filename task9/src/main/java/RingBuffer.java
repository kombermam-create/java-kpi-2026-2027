// head звідки читаємо tail  куди пишемо. Післякінця масиву індекс повертається на 0.
// head == tail означає пусто, тому одна клітинка завжди лишається вільною
public class RingBuffer {
    private final String[] items;
    private int head = 0;
    private int tail = 0;

    public RingBuffer(int capacity) {
        items = new String[capacity + 1];
    }

    private int next(int index) {
        return (index + 1) % items.length;
    }

    public synchronized void put(String item) throws InterruptedException {
        while (next(tail) == head) {   // буфер повний  чекаємо на місце
            wait();
        }
        items[tail] = item;
        tail = next(tail);
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (head == tail) {         // буфер порожній чекаємо на дані
            wait();
        }
        String item = items[head];
        items[head] = null;
        head = next(head);
        notifyAll();
        return item;
    }
}
