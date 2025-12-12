import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.Objects;

public class Main extends JFrame {

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 1: DATA TRANSFORMASI (MATRIX 2x2 + VECTOR)
    // ═══════════════════════════════════════════════════════════

    private double[][] Matrix = {
            {1, 0},
            {0, 1}
    };

    // Vector translasi
    private double translasiX = 0;
    private double translasiY = 0;

        private Bentuk shapeModel;

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 2: KOMPONEN GUI
    // ═══════════════════════════════════════════════════════════

    private Tampilan Panel;
    private JTextField transXinput, transYinput, rotasiInput, skalaXinput, skalaYinput;
    private JLabel penandaPosisi, infoDebug, matrixHasil;
    private JComboBox<String> pilihanBentuk;

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 3: KONSTRUKTOR & MAIN
    // ═══════════════════════════════════════════════════════════

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }

    public Main() {
        setTitle("2d kelompok 7");
        setSize(1100, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        initializeGUI();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 4: INISIALISASI GUI
    // ═══════════════════════════════════════════════════════════

    private void initializeGUI() {
        shapeModel = new Bentuk();

        Panel = new Tampilan(this, shapeModel);
        Panel.setPreferredSize(new Dimension(1000, 600));
        add(Panel, BorderLayout.CENTER);

    
        add(createControlPanel(), BorderLayout.SOUTH);
    }

    private JPanel createControlPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(248, 248, 248));

     
        mainPanel.add(sambutan());
        mainPanel.add(Box.createVerticalStrut(5));

        mainPanel.add(inputanKontrol());
        mainPanel.add(Box.createVerticalStrut(8));

        mainPanel.add(bentukBentuk());
        mainPanel.add(Box.createVerticalStrut(8));

        mainPanel.add(info());

        return mainPanel;
    }

    private JPanel sambutan() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(248, 248, 248));
        JLabel judul = new JLabel("Sile input nilai angka");
        judul.setFont(new Font("Arial", Font.BOLD, 13));
        judul.setForeground(new Color(0, 102, 204));
        panel.add(judul);
        return panel;
    }

    private JPanel inputanKontrol() {
        JPanel panel = new JPanel(new GridLayout(3, 6, 10, 8));
        panel.setBackground(new Color(248, 248, 248));

        panel.add(new JLabel("Translasi (x, y):", SwingConstants.RIGHT));
        transXinput = new JTextField();
        panel.add(transXinput);
        transYinput = new JTextField();
        panel.add(transYinput);
        JButton tombolTran = tombolTombol("Translasikan", new Color(70, 130, 180));
        panel.add(tombolTran);
        panel.add(new JLabel(""));
        panel.add(new JLabel(""));

        panel.add(new JLabel("Rotasi (derajat):", SwingConstants.RIGHT));
        rotasiInput = new JTextField();
        panel.add(rotasiInput);
        panel.add(new JLabel(""));
        JButton tombolRota = tombolTombol("Rotasikan", new Color(70, 130, 180));
        panel.add(tombolRota);
        panel.add(new JLabel(""));
        panel.add(new JLabel(""));

        panel.add(new JLabel("Skala (x, y):", SwingConstants.RIGHT));
        skalaXinput = new JTextField();
        panel.add(skalaXinput);
        skalaYinput = new JTextField();
        panel.add(skalaYinput);
        JButton tombolSkala = tombolTombol("Skalakan", new Color(70, 130, 180));
        panel.add(tombolSkala);

        JButton kombinasi = tombolTombol("Komposisi linear (S→R→T)", new Color(100, 150, 80));
        panel.add(kombinasi);
        panel.add(new JLabel(""));

        return panel;
    }

    private JPanel bentukBentuk() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panel.setBackground(new Color(248, 248, 248));

        panel.add(new JLabel("Bentuk:"));
        pilihanBentuk = new JComboBox<>(new String[]{
            "Persegi", "Segitiga", "Segi Lima", "Bintang", "Rumah", "Hexagon"
        });
        pilihanBentuk.addActionListener(e -> {
            shapeModel.setShape((String) Objects.requireNonNull(pilihanBentuk.getSelectedItem()));
            Panel.repaint();
        });
        panel.add(pilihanBentuk);

        JButton tombolReset = tombolTombol("Reset All", new Color(220, 80, 80));
        panel.add(tombolReset);

        return panel;
    }

    private JPanel info() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 3));
        panel.setBackground(new Color(248, 248, 248));

        penandaPosisi = new JLabel("Vector sekarang : (0.00, 0.00)");
        penandaPosisi.setFont(new Font("Arial", Font.BOLD, 12));
        penandaPosisi.setForeground(new Color(0, 102, 204));
        panel.add(penandaPosisi);

        matrixHasil = new JLabel("Matrix : [[1.00, 0.00], [0.00, 1.00]]");
        matrixHasil.setFont(new Font("Consolas", Font.PLAIN, 11));
        matrixHasil.setForeground(new Color(0, 128, 0));
        panel.add(matrixHasil);

        infoDebug = new JLabel("Masukkan angka yang sesuai");
        infoDebug.setFont(new Font("Arial", Font.PLAIN, 11));
        infoDebug.setForeground(new Color(51, 51, 51));
        panel.add(infoDebug);

        return panel;
    }

    private JButton tombolTombol (String text, Color color) {
        JButton tombol = new JButton(text);
        tombol.setBackground(color);
        tombol.setForeground(Color.WHITE);
        tombol.setFont(new Font("Arial", Font.BOLD, 11));
        tombol.setFocusPainted(false);

        if (text.equals("Translasikan")) {
            tombol.addActionListener(e -> Translasi());
        } else if (text.equals("Rotasikan")) {
            tombol.addActionListener(e -> Rotasi());
        } else if (text.equals("Skalakan")) {
            tombol.addActionListener(e -> Skala());
        } else if (text.contains("Komposisi linear")) {
            tombol.addActionListener(e -> Kombinasi());
        } else if (text.equals("Reset All")) {
            tombol.addActionListener(e -> resetTransformation());
        }

        return tombol;
    }

    // Translasi
    private void Translasi() {
        try {
            double x = Double.parseDouble(transXinput.getText());
            double y = Double.parseDouble(transYinput.getText());

            translasiX += x;
            translasiY += y;

            updateDisplay();
            Panel.repaint();
            infoDebug.setText("Translasi diterapkan: (" + x + ", " + y + ")");
        } catch (NumberFormatException ex) {
            showError("Input translasi tidak valid!");
        }
    }

   // Rotasi
    private void Rotasi() {
        try {
            double deg = Double.parseDouble(rotasiInput.getText());
            double rad = Math.toRadians(deg);

            Point2D center = shapeModel.titiktengahasal();

            translasiX -= center.getX();
            translasiY -= center.getY();

            double[][] R = Rumus.rotasiMatrix(rad);
            Matrix = Rumus.PerkalianMatrix(R, Matrix);

            double[] rotasiTranslasi = Rumus.Matriks(R, new double[]{translasiX, translasiY});
            translasiX = rotasiTranslasi[0];
            translasiY = rotasiTranslasi[1];

            translasiX += center.getX();
            translasiY += center.getY();

            updateDisplay();
            Panel.repaint();
            infoDebug.setText("Rotasi diterapkan: " + deg + "° (pivot center)");
        } catch (NumberFormatException ex) {
            showError("Input rotasi tidak valid!");
        }
    }

    // Skala
    private void Skala() {
        try {
            double sX = Double.parseDouble(skalaXinput.getText());
            double sY = Double.parseDouble(skalaYinput.getText());

            Point2D center = shapeModel.titiktengahasal();

            translasiX -= center.getX();
            translasiY -= center.getY();

            double[][] S = Rumus.skalaMatrix(sX, sY);
            Matrix = Rumus.PerkalianMatrix(S, Matrix);

            double[] scaledTranslation = Rumus.Matriks(S, new double[]{translasiX, translasiY});
            translasiX = scaledTranslation[0];
            translasiY = scaledTranslation[1];

            translasiX += center.getX();
            translasiY += center.getY();

            updateDisplay();
            Panel.repaint();
            infoDebug.setText("Skala diterapkan: (" + sX + ", " + sY + ") (pivot center)");
        } catch (NumberFormatException ex) {
            showError("Input scaling tidak valid!");
        }
    }

    // komposisi linear
    private void Kombinasi() {
        try {
            double sX = Double.parseDouble(skalaXinput.getText());
            double sY = Double.parseDouble(skalaYinput.getText());
            double deg = Double.parseDouble(rotasiInput.getText());
            double rad = Math.toRadians(deg);
            double x = Double.parseDouble(transXinput.getText());
            double y = Double.parseDouble(transYinput.getText());

            Point2D center = shapeModel.titiktengahasal();

            // Step 1: Translasi ke origin (pivot)
            translasiX -= center.getX();
            translasiY -= center.getY();

            // Step 2: Skala
            double[][] S = Rumus.skalaMatrix(sX, sY);
            Matrix = Rumus.PerkalianMatrix(S, Matrix);
            double[] temp = Rumus.Matriks(S, new double[]{translasiX, translasiY});
            translasiX = temp[0];
            translasiY = temp[1];

            // Step 3: Rotasi
            double[][] R = Rumus.rotasiMatrix(rad);
            Matrix = Rumus.PerkalianMatrix(R, Matrix);
            temp = Rumus.Matriks(R, new double[]{translasiX, translasiY});
            translasiX = temp[0];
            translasiY = temp[1];

            // Step 4: Translasi kembali dari pivot
            translasiX += center.getX();
            translasiY += center.getY();

            // Step 5: terapkan translasi akhir
            translasiX += x;
            translasiY += y;

            updateDisplay();
            Panel.repaint();
            infoDebug.setText("Kombinasi diterapkan: Scale→Rotate→Translate");
        } catch (NumberFormatException ex) {
            showError("Input kombinasi tidak valid!");
        }
    }

    // reset
    private void resetTransformation() {
        Matrix = new double[][]{{1, 0}, {0, 1}};
        translasiX = 0;
        translasiY = 0;
        updateDisplay();
        Panel.repaint();
        infoDebug.setText("Reset ke posisi awal");
    }

    // vektor sekarnag
    private void updateDisplay() {
        penandaPosisi.setText(String.format("Vector sekarang : (%.2f, %.2f)", translasiX, translasiY));
        matrixHasil.setText(String.format("Matrix : [[%.2f, %.2f], [%.2f, %.2f]]",
                Matrix[0][0], Matrix[0][1],
                Matrix[1][0], Matrix[1][1]));
    }
    // Peringatan eror
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
        infoDebug.setText(message);
    }

    //full transformasi titik
    public double[] transformPoint(double[] point) {
        double[] transformed = Rumus.Matriks(Matrix, point);
        transformed[0] += translasiX;
        transformed[1] += translasiY;
        return transformed;
    }
}