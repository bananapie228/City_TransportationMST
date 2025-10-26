package main;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

import static main.RandomGraphs.expectedEdges;
import static main.TheoryFit.fitScale;
import static main.TheoryFit.ln;

public class PerformanceTheoryOverlayTest {

    private static final int TRIALS = 8;

    @Test
    void runtimeVsVertices_overlay() throws Exception {
        double density = 0.30;
        int[] Vvals = new int[]{20, 40, 60, 80, 100, 120, 140, 160, 180, 200};
        double[] xs = toDouble(Vvals);

        double[] primMs = new double[Vvals.length];
        double[] kruskalMs = new double[Vvals.length];

        // warm-up for JIT stability
        { Graph w = RandomGraphs.connectedGraph(200, 0.3, 1, 100);
          new PrimMST().compute(w);
          new KruskalMST().compute(w); }

        // measure
        for (int i = 0; i < Vvals.length; i++) {
            int V = Vvals[i];
            long primSum = 0, kruskalSum = 0;

            for (int t = 0; t < TRIALS; t++) {
                Graph g = RandomGraphs.connectedGraph(V, density, 1, 100);
                long a = System.nanoTime();
                new PrimMST().compute(g);
                long b = System.nanoTime();
                new KruskalMST().compute(g);
                long c = System.nanoTime();
                primSum += (b - a);
                kruskalSum += (c - b);
            }
            primMs[i] = nsToMs(primSum / (double)TRIALS);
            kruskalMs[i] = nsToMs(kruskalSum / (double)TRIALS);
        }

        // theory curves
        double[] theoryPrim_ElnV = new double[Vvals.length];
        double[] theoryKruskal_ElnE = new double[Vvals.length];
        double[] theoryPrim_V2 = new double[Vvals.length]; // adjacency-matrix variant

        for (int i = 0; i < Vvals.length; i++) {
            int V = Vvals[i];
            int E = expectedEdges(V, density);
            theoryPrim_ElnV[i] = E * ln(V);            // O(E log V)
            theoryKruskal_ElnE[i] = E * ln(Math.max(E, 2)); // O(E log E)
            theoryPrim_V2[i] = (double)V * V;          // O(V^2)
        }

        // scale theory → ms
        double cPrim_ElnV = fitScale(primMs, theoryPrim_ElnV);
        double cKruskal_ElnE = fitScale(kruskalMs, theoryKruskal_ElnE);
        double cPrim_V2 = fitScale(primMs, theoryPrim_V2);

        double[] primTh = Arrays.stream(theoryPrim_ElnV).map(v -> cPrim_ElnV * v).toArray();
        double[] primV2 = Arrays.stream(theoryPrim_V2).map(v -> cPrim_V2 * v).toArray();
        double[] kruskalTh = Arrays.stream(theoryKruskal_ElnE).map(v -> cKruskal_ElnE * v).toArray();

        Map<String, double[][]> series = new LinkedHashMap<>();
        series.put("Prim (measured)", new double[][]{xs, primMs});
        series.put("Kruskal (measured)", new double[][]{xs, kruskalMs});
        series.put("Prim (theory ~ E·ln V)", new double[][]{xs, primTh});
        series.put("Prim (theory ~ V^2)", new double[][]{xs, primV2});
        series.put("Kruskal (theory ~ E·ln E)", new double[][]{xs, kruskalTh});

        ChartPlotter.saveMultiLine(
                series,
                "Runtime vs Vertices — Measured vs Theory (density = " + density + ")",
                "Vertices (V)", "Time (ms)",
                "docs/plots/runtime_vs_vertices_overlay.png"
        );
    }

    @Test
    void runtimeVsDensity_overlay() throws Exception {
        int V = 150;
        double[] densities = new double[]{0.10, 0.20, 0.30, 0.40, 0.50, 0.60, 0.70, 0.80, 0.90};
        double[] xs = Arrays.stream(densities).toArray();

        double[] primMs = new double[densities.length];
        double[] kruskalMs = new double[densities.length];

        // warm-up
        { Graph w = RandomGraphs.connectedGraph(200, 0.3, 1, 100);
          new PrimMST().compute(w);
          new KruskalMST().compute(w); }

        // measure
        for (int i = 0; i < densities.length; i++) {
            double d = densities[i];
            long primSum = 0, kruskalSum = 0;

            for (int t = 0; t < TRIALS; t++) {
                Graph g = RandomGraphs.connectedGraph(V, d, 1, 100);
                long a = System.nanoTime();
                new PrimMST().compute(g);
                long b = System.nanoTime();
                new KruskalMST().compute(g);
                long c = System.nanoTime();
                primSum += (b - a);
                kruskalSum += (c - b);
            }
            primMs[i] = nsToMs(primSum / (double)TRIALS);
            kruskalMs[i] = nsToMs(kruskalSum / (double)TRIALS);
        }

        // theory curves (functions of E(d))
        double[] theoryPrim_ElnV = new double[densities.length];
        double[] theoryKruskal_ElnE = new double[densities.length];
        for (int i = 0; i < densities.length; i++) {
            int E = expectedEdges(V, densities[i]);
            theoryPrim_ElnV[i] = E * ln(V);
            theoryKruskal_ElnE[i] = E * ln(Math.max(E, 2));
        }

        double cPrim = fitScale(primMs, theoryPrim_ElnV);
        double cKruskal = fitScale(kruskalMs, theoryKruskal_ElnE);
        double[] primTh = Arrays.stream(theoryPrim_ElnV).map(v -> cPrim * v).toArray();
        double[] kruskalTh = Arrays.stream(theoryKruskal_ElnE).map(v -> cKruskal * v).toArray();

        Map<String, double[][]> series = new LinkedHashMap<>();
        series.put("Prim (measured)", new double[][]{xs, primMs});
        series.put("Kruskal (measured)", new double[][]{xs, kruskalMs});
        series.put("Prim (theory ~ E·ln V)", new double[][]{xs, primTh});
        series.put("Kruskal (theory ~ E·ln E)", new double[][]{xs, kruskalTh});

        ChartPlotter.saveMultiLine(
                series,
                "Runtime vs Density — Measured vs Theory (V = " + V + ")",
                "Density", "Time (ms)",
                "docs/plots/runtime_vs_density_overlay.png"
        );
    }

    private static double nsToMs(double ns) { return ns / 1_000_000.0; }
    private static double[] toDouble(int[] arr) { double[] d = new double[arr.length]; for (int i=0;i<arr.length;i++) d[i]=arr[i]; return d; }
}