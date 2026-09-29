import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

// Model: зберігає набір фігур і виконує обчислення над ним
public class ShapeModel {
    private static final String[] COLORS = {"Red", "Green", "Blue", "Yellow", "Black", "White"};
    private static final double[] SIZES = {2.0, 3.5, 4.0, 5.5, 6.0, 7.5, 8.0, 9.5, 10.0, 12.0};

    private final Shape[] shapes;
    private final Random random = new Random();

    public ShapeModel(int size) {
        shapes = new Shape[size];
        generate();
    }

    private void generate() {
        for (int i = 0; i < shapes.length; i++) {
            String color = COLORS[random.nextInt(COLORS.length)];
            switch (random.nextInt(3)) {
                case 0:
                    shapes[i] = new Rectangle(color, randomSize(), randomSize());
                    break;
                case 1:
                    shapes[i] = new Triangle(color, randomSize(), randomSize());
                    break;
                default:
                    shapes[i] = new Circle(color, randomSize());
            }
        }
    }

    private double randomSize() {
        return SIZES[random.nextInt(SIZES.length)];
    }

    public Shape[] getShapes() {
        return shapes;
    }

    public double totalArea() {
        double sum = 0;
        for (Shape s : shapes) {
            sum += s.calcArea();
        }
        return sum;
    }

    public int countByType(Class<? extends Shape> type) {
        int count = 0;
        for (Shape s : shapes) {
            if (type.isInstance(s)) {
                count++;
            }
        }
        return count;
    }

    public double totalAreaByType(Class<? extends Shape> type) {
        double sum = 0;
        for (Shape s : shapes) {
            if (type.isInstance(s)) {
                sum += s.calcArea();
            }
        }
        return sum;
    }

    public Shape[] sortedByArea() {
        Shape[] copy = shapes.clone();
        Comparator<Shape> byArea = Comparator.comparingDouble(Shape::calcArea);
        Arrays.sort(copy, byArea);
        return copy;
    }

    public Shape[] sortedByColor() {
        Shape[] copy = shapes.clone();
        Comparator<Shape> byColor = Comparator.comparing(Shape::getShapeColor);
        Arrays.sort(copy, byColor);
        return copy;
    }
}
