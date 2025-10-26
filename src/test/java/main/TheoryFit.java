package main;

public class TheoryFit {
    public static double fitScale(double[] y, double[] g) {
        double num = 0, den = 0;
        for (int i = 0; i < y.length; i++) { num += y[i] * g[i]; den += g[i] * g[i]; }
        return den == 0 ? 0 : num / den;
    }
    public static double ln(double x) { return Math.log(Math.max(x, 1.0000001)); }
}