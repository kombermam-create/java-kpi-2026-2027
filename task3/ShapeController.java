import java.util.List;

// Controller: керує взаємодією між Model і View
public class ShapeController {
    private final ShapeModel model;
    private final ShapeView view;

    public ShapeController() {
        this.model = new ShapeModel(10);
        this.view = new ShapeView();
    }

    public void run() {
        view.printShapes("Початковий набір фігур:", model.getShapes());
        view.drawAll(model.getShapes());

        view.printTotalArea(model.totalArea());

        for (Class<? extends Shape> type : List.of(Rectangle.class, Triangle.class, Circle.class)) {
            view.printTotalAreaByType(type.getSimpleName(), model.totalAreaByType(type));
        }

        view.printShapes("Набір, впорядкований за зростанням площі:", model.sortedByArea());

        view.printShapes("Набір, впорядкований за кольором:", model.sortedByColor());
    }
}
