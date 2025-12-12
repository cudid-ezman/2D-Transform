import java.awt.geom.Point2D;

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 8: SHAPE MANAGEMENT
    // ═══════════════════════════════════════════════════════════

public class Bentuk {

    private double[][] titikAwal = {
            {-40, -40},
            {40, -40},
            {40, 40},
            {-40, 40}
    };

    public double[][] getTitikAwal() {
        return titikAwal;
    }

    public void setShape(String selected) {
        switch (selected) {
            case "Persegi":
                titikAwal = new double[][]{
                        {-40, -40}, {40, -40}, {40, 40}, {-40, 40}
                };
                break;
            case "Segitiga":
                titikAwal = new double[][]{
                        {0, -50}, {43, 25}, {-43, 25}
                };
                break;
            case "Segi Lima":
                titikAwal = polygon(5);
                break;
            case "Hexagon":
                titikAwal = polygon(6);
                break;
            case "Bintang":
                titikAwal = bintang();
                break;
            case "Rumah":
                titikAwal = new double[][]{
                        {-40, 0}, {-40, 30}, {0, 50}, {40, 30}, {40, 0},
                        {25, 0}, {25, -30}, {-25, -30}, {-25, 0}
                };
                break;
        }
    }

    private double[][] polygon(int sides) {
        double[][] points = new double[sides][2];
        for (int i = 0; i < sides; i++) {
            double angle = Math.toRadians(i * 360.0 / sides - 90);
            points[i][0] = (double) 45 * Math.cos(angle);
            points[i][1] = (double) 45 * Math.sin(angle);
        }
        return points;
    }

    private double[][] bintang() {
        double[][] starPoints = new double[5 * 2][2];
        for (int i = 0; i < 5 * 2; i++) {
            double angle = Math.toRadians(i * 180.0 / 5 - 90);
            double radius = (i % 2 == 0) ? (double) 45 : (double) 20;
            starPoints[i][0] = radius * Math.cos(angle);
            starPoints[i][1] = radius * Math.sin(angle);
        }
        return starPoints;
    }

    public Point2D titiktengahasal() {
        double cx = 0, cy = 0;
        for (double[] doubles : titikAwal) {
            cx += doubles[0];
            cy += doubles[1];
        }
        return new Point2D.Double(cx / titikAwal.length, cy / titikAwal.length);
    }
}
