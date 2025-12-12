import javax.swing.*;
import java.awt.*;

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 5: PANEL (RENDERING) 
    // ═══════════════════════════════════════════════════════════

public class Tampilan extends JPanel {

    private final Main owner;
    private final Bentuk shapeModel;

    public Tampilan(Main owner, Bentuk shapeModel) {
        this.owner = owner;
        this.shapeModel = shapeModel;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D mentahan = (Graphics2D) g;
        mentahan.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        drawGrid(mentahan);
        drawAxes(mentahan, centerX, centerY);
        drawOriginalShape(mentahan, centerX, centerY);
        drawTransformedShape(mentahan, centerX, centerY);
        drawLegend(mentahan);
        drawMatrixInfo(mentahan);
    }

    private void drawGrid(Graphics2D mentahan) {
        mentahan.setColor(new Color(230, 230, 230));
        for (int i = 0; i < getWidth(); i += 20) {
            mentahan.drawLine(i, 0, i, getHeight());
        }
        for (int i = 0; i < getHeight(); i += 20) {
            mentahan.drawLine(0, i, getWidth(), i);
        }
    }

    private void drawAxes(Graphics2D mentahan, int centerX, int centerY) {
        mentahan.setStroke(new BasicStroke(2f));

        // sumbu X (Merah)
        mentahan.setColor(Color.RED);
        mentahan.drawLine(0, centerY, getWidth(), centerY);
        mentahan.fillPolygon(new int[]{getWidth() - 10, getWidth() - 20, getWidth() - 20},
                new int[]{centerY, centerY - 5, centerY + 5}, 3);
        mentahan.drawString("X", getWidth() - 30, centerY - 10);

        // sumbu Y (Hijau)
        mentahan.setColor(Color.GREEN);
        mentahan.drawLine(centerX, 0, centerX, getHeight());
        mentahan.fillPolygon(new int[]{centerX, centerX - 5, centerX + 5},
                new int[]{10, 20, 20}, 3);
        mentahan.drawString("Y", centerX + 10, 25);

        // Origin
        mentahan.setColor(Color.BLACK);
        mentahan.fillOval(centerX - 3, centerY - 3, 6, 6);
        mentahan.drawString("O", centerX + 8, centerY - 8);
    }

    private void drawOriginalShape(Graphics2D mentahan, int centerX, int centerY) {
        Polygon poly = createPolygon(shapeModel.getTitikAwal(), centerX, centerY, false);
        mentahan.setColor(new Color(200, 200, 200, 100));
        mentahan.fillPolygon(poly);
        mentahan.setColor(new Color(150, 150, 150));
        mentahan.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        mentahan.drawPolygon(poly);
    }

    private void drawTransformedShape(Graphics2D mentahan, int centerX, int centerY) {
        Polygon poly = createPolygon(shapeModel.getTitikAwal(), centerX, centerY, true);

        Rectangle bounds = poly.getBounds();
        GradientPaint gradient = new GradientPaint(
                bounds.x, bounds.y, new Color(100, 180, 255, 200),
                bounds.x + bounds.width, bounds.y + bounds.height, new Color(30, 100, 200, 200)
        );
        mentahan.setPaint(gradient);
        mentahan.fillPolygon(poly);

        mentahan.setColor(new Color(30, 100, 200));
        mentahan.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        mentahan.drawPolygon(poly);

        mentahan.setColor(new Color(255, 100, 100));
        for (int i = 0; i < poly.npoints; i++) {
            int x = poly.xpoints[i];
            int y = poly.ypoints[i];
            mentahan.fillOval(x - 5, y - 5, 10, 10);
            mentahan.setColor(Color.BLACK);
            mentahan.setFont(new Font("Arial", Font.PLAIN, 9));
            mentahan.drawString("P" + i, x + 8, y - 8);
            mentahan.setColor(new Color(255, 100, 100));
        }

        int[] center = getCenterPoint(poly);
        mentahan.setColor(new Color(255, 150, 0));
        mentahan.fillOval(center[0] - 6, center[1] - 6, 12, 12);
        mentahan.setColor(new Color(200, 100, 0));
        mentahan.setStroke(new BasicStroke(2f));
        mentahan.drawOval(center[0] - 6, center[1] - 6, 12, 12);
    }

    private Polygon createPolygon(double[][] points, int offsetX, int offsetY, boolean transform) {
        int n = points.length;
        int[] xPoints = new int[n];
        int[] yPoints = new int[n];

        for (int i = 0; i < n; i++) {
            double[] point;
            if (transform) {
                point = owner.transformPoint(points[i]);
            } else {
                point = points[i];
            }
            xPoints[i] = (int) Math.round(point[0] + offsetX);
            yPoints[i] = (int) Math.round(-point[1] + offsetY);
        }

        return new Polygon(xPoints, yPoints, n);
    }

    private int[] getCenterPoint(Polygon poly) {
        int cx = 0, cy = 0;
        for (int i = 0; i < poly.npoints; i++) {
            cx += poly.xpoints[i];
            cy += poly.ypoints[i];
        }
        return new int[]{cx / poly.npoints, cy / poly.npoints};
    }

    private void drawLegend(Graphics2D mentahan) {
        int x = 10, y = 20;
        mentahan.setFont(new Font("Arial", Font.BOLD, 11));

        mentahan.setColor(new Color(150, 150, 150));
        mentahan.fillRect(x, y, 15, 15);
        mentahan.setColor(Color.BLACK);
        mentahan.drawString("Bentuk Asal", x + 20, y + 12);

        y += 20;
        mentahan.setColor(new Color(30, 100, 200));
        mentahan.fillRect(x, y, 15, 15);
        mentahan.setColor(Color.BLACK);
        mentahan.drawString("Hasil Transformasi", x + 20, y + 12);

        y += 20;
        mentahan.setColor(new Color(255, 100, 100));
        mentahan.fillOval(x + 3, y + 3, 9, 9);
        mentahan.setColor(Color.BLACK);
        mentahan.drawString("Vertex Points", x + 20, y + 12);

        y += 20;
        mentahan.setColor(new Color(255, 150, 0));
        mentahan.fillOval(x + 3, y + 3, 9, 9);
        mentahan.setColor(Color.BLACK);
        mentahan.drawString("Center Point (Pivot)", x + 20, y + 12);
    }

    private void drawMatrixInfo(Graphics2D mentahan) {
        mentahan.setColor(new Color(0, 0, 0, 180));
        mentahan.setFont(new Font("Arial", Font.BOLD, 12));
        mentahan.drawString("Matrix 2x2", getWidth() - 150, 20);
        mentahan.setFont(new Font("Consolas", Font.PLAIN, 10));
        mentahan.drawString("[Transformasi Linear]", getWidth() - 150, 35);
    }
}