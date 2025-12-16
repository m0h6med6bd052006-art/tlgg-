import javax.swing.JPanel;
import java.awt.Graphics;

public class DrawablePanel extends JPanel {

    private Drawable[] shapes;

    public DrawablePanel(Drawable[] shapes) {
        this.shapes = shapes;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int x = 20;
        int y = 40;

        for (Drawable d : shapes) {
            d.draw(g, x, y, 100);
            x += 150;
        }
    }
}
