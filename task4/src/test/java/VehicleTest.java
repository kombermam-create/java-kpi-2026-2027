import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    @Test
    void busTakesAnyPassengers() {
        Bus bus = new Bus(20);
        bus.boardPassenger(new Human("Олена"));
        bus.boardPassenger(new Firefighter("Андрій"));
        bus.boardPassenger(new Policeman("Сергій"));

        assertEquals(20, bus.getMaxSeats());
        assertEquals(3, bus.getOccupiedSeats());
    }

    @Test
    void taxiTakesAnyPassengers() {
        Taxi taxi = new Taxi(4);
        taxi.boardPassenger(new Human("Марія"));
        taxi.boardPassenger(new Policeman("Дмитро"));
        taxi.boardPassenger(new Firefighter("Тарас"));

        assertEquals(3, taxi.getOccupiedSeats());
    }

    @Test
    void fireTruckTakesFirefighters() {
        FireTruck truck = new FireTruck(6);
        truck.boardPassenger(new Firefighter("Тарас"));
        truck.boardPassenger(new Firefighter("Ігор"));

        assertEquals(2, truck.getOccupiedSeats());
    }

    @Test
    void policeCarTakesPolicemen() {
        PoliceCar car = new PoliceCar(4);
        car.boardPassenger(new Policeman("Олег"));

        assertEquals(1, car.getOccupiedSeats());
    }

    @Test
    void boardAllAcceptsListOfSubtype() {
        List<Firefighter> team = List.of(new Firefighter("Тарас"), new Firefighter("Ігор"));

        Bus bus = new Bus(10);
        bus.boardAll(team);
        FireTruck truck = new FireTruck(10);
        truck.boardAll(team);

        assertEquals(2, bus.getOccupiedSeats());
        assertEquals(2, truck.getOccupiedSeats());
    }

    @Test
    void boardingFullVehicleThrows() {
        PoliceCar car = new PoliceCar(1);
        car.boardPassenger(new Policeman("Олег"));

        assertThrows(IllegalStateException.class, () -> car.boardPassenger(new Policeman("Віктор")));
        assertEquals(1, car.getOccupiedSeats());
    }

    @Test
    void dropPassenger() {
        Taxi taxi = new Taxi(4);
        Human maria = new Human("Марія");
        taxi.boardPassenger(maria);

        taxi.dropPassenger(maria);

        assertEquals(0, taxi.getOccupiedSeats());
    }

    @Test
    void droppingMissingPassengerThrows() {
        Bus bus = new Bus(10);
        bus.boardPassenger(new Human("Олена"));

        assertThrows(IllegalArgumentException.class, () -> bus.dropPassenger(new Human("Петро")));
        assertEquals(1, bus.getOccupiedSeats());
    }
}
