import java.util.List;

public class Main {
    public static void main(String[] args) {
        Bus bus = new Bus(30);
        bus.boardPassenger(new Human("Олена"));
        bus.boardPassenger(new Firefighter("Андрій"));
        bus.boardPassenger(new Policeman("Сергій"));

        Taxi taxi = new Taxi(4);
        taxi.boardPassenger(new Human("Марія"));
        taxi.boardPassenger(new Policeman("Дмитро"));

        FireTruck fireTruck = new FireTruck(6);
        fireTruck.boardAll(List.of(new Firefighter("Тарас"), new Firefighter("Ігор")));

        PoliceCar policeCar = new PoliceCar(2);
        Policeman oleh = new Policeman("Олег");
        policeCar.boardPassenger(oleh);
        policeCar.boardPassenger(new Policeman("Віктор"));

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        for (Vehicle<? extends Human> car : road.carsInRoad) {
            System.out.println(car);
        }
        System.out.println("Людей на дорозі: " + road.getCountOfHumans());

        try {
            policeCar.boardPassenger(new Policeman("Павло"));
        } catch (IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        policeCar.dropPassenger(oleh);
        try {
            policeCar.dropPassenger(oleh);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        System.out.println("Людей на дорозі після висадки: " + road.getCountOfHumans());
    }
}
