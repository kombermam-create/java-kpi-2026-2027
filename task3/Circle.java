public class Circle extends Shape {
    private double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.printf("[Малюнок] Коло радіусом %.1f, колір %s%n", radius, shapeColor);
    }

    @Override
    public String toString() {
        return String.format("Circle[color=%s, radius=%.1f, area=%.2f]",
                shapeColor, radius, calcArea());
    }
}
