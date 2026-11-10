import java.io.Serializable;

// Serializable дозволяє записувати фігури у файл через ObjectOutputStream
public abstract class Shape implements Drawable, Serializable {
    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString() {
        return String.format("%s[color=%s, area=%.2f]", getClass().getSimpleName(), shapeColor, calcArea());
    }
}
