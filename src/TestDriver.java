import javax.swing.JFrame;
import java.io.*;
import java.util.ArrayList;

public class TestDriver {

    public static void main(String[] args) {

        ArrayList<Drawable> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {

            int n = Integer.parseInt(br.readLine());

            for (int i = 0; i < n; i++) {
                String[] parts = br.readLine().split(" ");
                String type = parts[0];
                double value = Double.parseDouble(parts[1]);

                if (type.equalsIgnoreCase("circle"))
                    list.add(new Circle(value));
                else if (type.equalsIgnoreCase("cube"))
                    list.add(new Cube(value));
                else if (type.equalsIgnoreCase("square"))
                    list.add(new Square(value));
            }

        } catch (Exception e) {
            System.out.println("Error reading file");
        }

        Drawable[] shapes = list.toArray(new Drawable[0]);

        double sum = 0;
        for (Drawable d : shapes)
            sum += d.getArea();

        try (PrintWriter pw = new PrintWriter("sumAreas.txt")) {
            pw.println(sum);
        } catch (Exception e) {}

        JFrame frame = new JFrame("Shapes GUI");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new DrawablePanel(shapes));
        frame.setVisible(true);
    }
}
