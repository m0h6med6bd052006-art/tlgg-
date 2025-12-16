public interface Drawable {
    double getArea();
    void draw(java.awt.Graphics g, int x, int y, int maxSize);
    String getName();
}
