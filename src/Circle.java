import java.awt.Graphics;

public class Circle implements Drawable {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw(Graphics g, int x, int y, int maxSize) {
        int diameter = (int)Math.min(maxSize, radius * 2);
        g.drawOval(x, y, diameter, diameter);
        g.drawString("Circle r=" + radius, x, y - 5);
    }

    @Override
    public String getName() {
        return "circle";
    }
}
