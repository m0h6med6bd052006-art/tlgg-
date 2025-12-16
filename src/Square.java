import java.awt.Graphics;

public class Square implements Drawable {

    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public void draw(Graphics g, int x, int y, int maxSize) {
        int s = (int)Math.min(maxSize, side);
        g.drawRect(x, y, s, s);
        g.drawString("Square a=" + side, x, y - 5);
    }

    @Override
    public String getName() {
        return "square";
    }
}
