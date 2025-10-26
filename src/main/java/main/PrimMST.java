package main;

import java.util.*;

public class PrimMST {
    private long comparisons = 0;
    private long pqOps = 0;

    public MSTResult compute(Graph g) {
        long t0 = System.nanoTime();

        int n = g.V();
        if (n == 0) {
            long t1 = System.nanoTime();
            return MSTResult.empty(0, 0, (t1 - t0) / 1_000_000.0, true, "empty graph");
        }

        boolean[] used = new boolean[n];
        double[] best = new double[n];
        int[] parent = new int[n];
        Arrays.fill(best, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);

        // PQ of (vertex, key)
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> Double.longBitsToDouble(a[1])));
        best[0] = 0.0;
        pq.add(new int[]{0, Double.valueOf(0.0).hashCode()}); pqOps++;

        List<Edge> mst = new ArrayList<>();
        double total = 0.0;
        int visited = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll(); pqOps++;
            int u = cur[0];
            if (used[u]) continue;
            used[u] = true;
            visited++;

            if (parent[u] != -1) {
                Edge e = new Edge(parent[u], u, best[u]);
                mst.add(e);
                total += e.weight;
            }

            for (Edge e : g.adj(u)) {
                int v = e.other(u);
                comparisons++;
                if (!used[v] && e.weight < best[v]) {
                    best[v] = e.weight;
                    parent[v] = u;
                    // store weight via long bits to keep comparator simple
                    pq.add(new int[]{v, Double.valueOf(best[v]).hashCode()}); pqOps++;
                }
            }
        }

        long t1 = System.nanoTime();
        boolean connected = (visited == n);
        if (!connected) {
            // forest: edges < V - 1
            return new MSTResult(mst, total, g.V(), g.E(),
                    Map.of("comparisons", comparisons, "queue_ops", pqOps),
                    (t1 - t0) / 1_000_000.0, false, "graph disconnected → minimum spanning forest returned");
        }
        return new MSTResult(mst, total, g.V(), g.E(),
                Map.of("comparisons", comparisons, "queue_ops", pqOps),
                (t1 - t0) / 1_000_000.0, true, null);
    }
}
