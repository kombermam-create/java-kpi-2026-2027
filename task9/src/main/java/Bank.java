public class Bank {

    // Блокуємо обидва рахунки. Щоб не було deadlock завжди беремо замки
    // в одному порядку спочатку рахунок з меншим id, потім з більшим.
    // Тоді два потоки ніколи не чекатимуть один на одного по колу.
    public boolean transfer(Account from, Account to, int amount) {
        if (from == to) {
            return false;
        }
        Account first = from.getId() < to.getId() ? from : to;
        Account second = from.getId() < to.getId() ? to : from;

        synchronized (first) {
            synchronized (second) {
                if (from.getBalance() < amount) {
                    return false;   // баланс не може стати від'ємним
                }
                from.withdraw(amount);
                to.deposit(amount);
                return true;
            }
        }
    }
}
