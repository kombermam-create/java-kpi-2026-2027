import java.io.IOException;
import java.util.Scanner;

// Controller: читає команди з клавіатури і керує взаємодією між Model і View
public class ShapeController {
    private final ShapeModel model;
    private final ShapeView view;
    private final Scanner in;

    public ShapeController(Scanner in) {
        this.model = new ShapeModel(10);
        this.view = new ShapeView();
        this.in = in;
    }

    public void run() {
        while (true) {
            view.printMenu();
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> view.printShapes("Поточний набір фігур:", model.getShapes());
                case "2" -> view.drawAll(model.getShapes());
                case "3" -> view.printTotalArea(model.totalArea());
                case "4" -> areaByType();
                case "5" -> findByColor();
                case "6" -> view.printShapes("Набір, впорядкований за зростанням площі:", model.sortedByArea());
                case "7" -> view.printShapes("Набір, впорядкований за кольором:", model.sortedByColor());
                case "8" -> generate();
                case "9" -> save();
                case "10" -> load();
                case "0" -> {
                    return;
                }
                default -> view.printMessage("Немає такого пункту меню");
            }
        }
    }

    private void areaByType() {
        view.printPrompt("Введіть тип фігури (Rectangle, Triangle, Circle): ");
        String type = in.nextLine().trim();
        view.printTotalAreaByType(type, model.totalAreaByType(type));
    }

    private void findByColor() {
        view.printPrompt("Введіть колір (Red, Green, Blue, Yellow, Black, White): ");
        String color = in.nextLine().trim();
        view.printShapes("Фігури кольору " + color + ":", model.findByColor(color));
    }

    private void generate() {
        view.printPrompt("Скільки фігур згенерувати? ");
        try {
            int size = Integer.parseInt(in.nextLine().trim());
            model.generate(size);
            view.printShapes("Новий набір фігур:", model.getShapes());
        } catch (NumberFormatException e) {
            view.printMessage("Помилка: потрібно ввести ціле число");
        } catch (IllegalArgumentException e) {
            view.printMessage("Помилка: " + e.getMessage());
        }
    }

    private String askFileName() {
        view.printPrompt("Введіть шлях і ім'я файлу (Enter = shapes.dat): ");
        String fileName = in.nextLine().trim();
        return fileName.isEmpty() ? "shapes.dat" : fileName;
    }

    private void save() {
        String fileName = askFileName();
        try {
            ShapeFileStorage.save(model.getShapes(), fileName);
            view.printMessage("Набір з " + model.getShapes().length + " фігур збережено у файл " + fileName);
        } catch (IOException e) {
            view.printMessage("Помилка збереження: " + e.getMessage());
        }
    }

    private void load() {
        String fileName = askFileName();
        try {
            Shape[] loaded = ShapeFileStorage.load(fileName);
            model.setShapes(loaded);
            view.printShapes("Набір прочитано з файлу " + fileName + ":", loaded);
        } catch (IOException | ClassNotFoundException e) {
            view.printMessage("Помилка читання: " + e.getMessage());
        }
    }
}
