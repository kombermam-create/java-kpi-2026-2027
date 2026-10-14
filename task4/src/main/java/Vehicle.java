import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {
    private final int maxSeats;
    private final List<T> passengers = new ArrayList<>();

    public Vehicle(int maxSeats) {
        this.maxSeats = maxSeats;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void boardPassenger(T passenger) {
        if (passengers.size() >= maxSeats) {
            throw new IllegalStateException("Немає вільних місць для " + passenger);
        }
        passengers.add(passenger);
    }

    public void boardAll(List<? extends T> people) {
        for (T person : people) {
            boardPassenger(person);
        }
    }

    public void dropPassenger(T passenger) {
        if (!passengers.remove(passenger)) {
            throw new IllegalArgumentException(passenger + " не їде в цьому транспорті");
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + passengers.size() + "/" + maxSeats + " " + passengers;
    }
}
