public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String shapeColor, double width, double height) {
        super(shapeColor);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.printf("[Малюнок] Прямокутник %.1fx%.1f, колір %s%n", width, height, shapeColor);
    }

    @Override
    public String toString() {
        return String.format("Rectangle[color=%s, width=%.1f, height=%.1f, area=%.2f]",
                shapeColor, width, height, calcArea());
    }
}
