import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoadTest {

    @Test
    void emptyRoad() {
        assertEquals(0, new Road().getCountOfHumans());
    }

    @Test
    void countsHumansInAllVehicles() {
        Bus bus = new Bus(30);
        bus.boardPassenger(new Human("Олена"));
        bus.boardPassenger(new Policeman("Сергій"));

        Taxi taxi = new Taxi(4);
        taxi.boardPassenger(new Firefighter("Андрій"));

        FireTruck truck = new FireTruck(6);
        truck.boardPassenger(new Firefighter("Тарас"));
        truck.boardPassenger(new Firefighter("Ігор"));

        PoliceCar policeCar = new PoliceCar(4);
        policeCar.boardPassenger(new Policeman("Олег"));

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(truck);
        road.addCarToRoad(policeCar);

        assertEquals(4, road.carsInRoad.size());
        assertEquals(6, road.getCountOfHumans());
    }

    @Test
    void countChangesAfterDrop() {
        Taxi taxi = new Taxi(4);
        Human maria = new Human("Марія");
        taxi.boardPassenger(maria);
        taxi.boardPassenger(new Human("Петро"));

        Road road = new Road();
        road.addCarToRoad(taxi);
        taxi.dropPassenger(maria);

        assertEquals(1, road.getCountOfHumans());
    }
}
