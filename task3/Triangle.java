public class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(String shapeColor, double base, double height) {
        super(shapeColor);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return 0.5 * base * height;
    }

    @Override
    public void draw() {
        System.out.printf("[Малюнок] Трикутник з основою %.1f і висотою %.1f, колір %s%n", base, height, shapeColor);
    }

    @Override
    public String toString() {
        return String.format("Triangle[color=%s, base=%.1f, height=%.1f, area=%.2f]",
                shapeColor, base, height, calcArea());
    }
}
