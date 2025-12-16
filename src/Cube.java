import java.awt.Graphics;

public class Cube implements Drawable {

    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return 6 * side * side;
    }

    @Override
    public void draw(Graphics g, int x, int y, int maxSize) {
        int size = (int)Math.min(maxSize, side);
        g.drawRect(x, y, size, size);
        g.drawString("Cube a=" + side, x, y - 5);
    }

    @Override
    public String getName() {
        return "cube";
    }
}
