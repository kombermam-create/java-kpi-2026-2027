// View: виводить дані на консоль
public class ShapeView {

    public void printShapes(String title, Shape[] shapes) {
        System.out.println("\n" + title);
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

    public void printTotalAreaByType(String typeName, double area, boolean found) {
        if (!found) {
            System.out.println("\nФігур типу " + typeName + " у наборі не знайдено.");
        } else {
            System.out.printf("%nСумарна площа фігур типу %s: %.2f%n", typeName, area);
        }
    }
}
