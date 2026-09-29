import java.util.Random;

// Controller: керує взаємодією між Model і View
public class ShapeController {
    private static final Class<?>[] SHAPE_TYPES = {Rectangle.class, Triangle.class, Circle.class};

    private final ShapeModel model;
    private final ShapeView view;
    private final Random random = new Random();

    public ShapeController() {
        this.model = new ShapeModel(10);
        this.view = new ShapeView();
    }

    @SuppressWarnings("unchecked")
    public void run() {
        view.printShapes("Початковий набір фігур:", model.getShapes());
        view.drawAll(model.getShapes());

        view.printTotalArea(model.totalArea());

        Class<? extends Shape> randomType = (Class<? extends Shape>) SHAPE_TYPES[random.nextInt(SHAPE_TYPES.length)];
        int count = model.countByType(randomType);
        double areaByType = model.totalAreaByType(randomType);
        view.printTotalAreaByType(randomType.getSimpleName(), areaByType, count > 0);

        view.printShapes("Набір, впорядкований за зростанням площі:", model.sortedByArea());

        view.printShapes("Набір, впорядкований за кольором:", model.sortedByColor());
    }
}
