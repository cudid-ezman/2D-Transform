public class Rumus {

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 6: LOGIKA TRANSFORMASI
    // ═══════════════════════════════════════════════════════════

    // Rumus Rotasi
    public static double[][] rotasiMatrix(double theta) {
        double c = Math.cos(theta);
        double s = Math.sin(theta);
        return new double[][]{
                {c, -s},
                {s, c}
        };
    }

    // Rumus Skala
    public static double[][] skalaMatrix(double sX, double sY) {
        return new double[][]{
                {sX, 0},
                {0, sY}
        };
    }

    // ═══════════════════════════════════════════════════════════
    // BAGIAN 7: OPERASI MATRIX 2x2
    // ═══════════════════════════════════════════════════════════

    // Perkalian Matriks
    public static double[][] PerkalianMatrix(double[][] A, double[][] B) {
        double[][] C = new double[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                C[i][j] = 0;
                for (int k = 0; k < 2; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }

    // matriks ke vektor = M * v
    public static double[] Matriks(double[][] M, double[] v) {
        double[] result = new double[2];
        result[0] = M[0][0] * v[0] + M[0][1] * v[1];
        result[1] = M[1][0] * v[0] + M[1][1] * v[1];
        return result;
    }
}