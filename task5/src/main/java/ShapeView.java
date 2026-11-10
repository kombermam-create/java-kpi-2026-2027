// View: виводить дані на консоль
public class ShapeView {

    public void printMenu() {
        System.out.println("\n----- Фігури -----");
        System.out.println("1 - Показати набір фігур");
        System.out.println("2 - Намалювати фігури");
        System.out.println("3 - Сумарна площа всіх фігур");
        System.out.println("4 - Сумарна площа фігур заданого типу");
        System.out.println("5 - Знайти фігури заданого кольору");
        System.out.println("6 - Впорядкувати за площею");
        System.out.println("7 - Впорядкувати за кольором");
        System.out.println("8 - Згенерувати новий набір");
        System.out.println("9 - Зберегти набір у файл");
        System.out.println("10 - Прочитати набір з файлу");
        System.out.println("0 - Назад");
        System.out.print("Ваш вибір: ");
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printPrompt(String prompt) {
        System.out.print(prompt);
    }

    public void printShapes(String title, Shape[] shapes) {
        System.out.println("\n" + title);
        if (shapes.length == 0) {
            System.out.println("(немає фігур)");
        }
        for (Shape s : shapes) {
            System.out.println(s);
        }
    }

    public void drawAll(Shape[] shapes) {
        System.out.println("\nМалювання фігур:");
        for (Shape s : shapes) {
            s.draw();
        }
    }

    public void printTotalArea(double area) {
        System.out.printf("%nСумарна площа всіх фігур: %.2f%n", area);
    }

    public void printTotalAreaByType(String typeName, double area) {
        if (area == 0) {
            System.out.println("\nФігур типу " + typeName + " у наборі не знайдено.");
        } else {
            System.out.printf("%nСумарна площа фігур типу %s: %.2f%n", typeName, area);
        }
    }
}
