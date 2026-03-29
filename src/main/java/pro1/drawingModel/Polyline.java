package pro1.drawingModel;

import java.awt.*;
import java.util.List;

public class Polyline implements Drawable {
    private List<Point> points;
    private int thickness;
    private String color;

    public Polyline(List<Point> points, int thickness, String color) {
        this.points = points;
        this.thickness = thickness;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g) {
        if (points == null || points.size() < 2) {
            return;
        }

        g.setStroke(new BasicStroke(this.thickness));
        g.setColor(Color.decode(this.color));

        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            g.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
}