package main;
import java.util.*;

public class KruskalMST {
    private static final double EPS = 1e-12;
    private long comparisons = 0;
    private long unions = 0;
    private long finds = 0;

    public MSTResult compute(Graph g) {
        long t0 = System.nanoTime();

        List<Edge> edges = new ArrayList<>(g.getEdges());
        edges.sort((a, b) -> {
            comparisons++;
            double d = a.weight - b.weight;
            if (Math.abs(d) < EPS) return 0;
            return d < 0 ? -1 : 1;
        });

        UnionFind uf = new UnionFind(g.V());
        List<Edge> mst = new ArrayList<>();
        double total = 0.0;

        for (Edge e : edges) {
            int ru = uf.find(e.u); finds++;
            int rv = uf.find(e.v); finds++;
            if (ru != rv) {
                if (uf.union(ru, rv)) { unions++; }
                mst.add(e);
                total += e.weight;
                if (mst.size() == g.V() - 1) break; // complete if connected
            }
        }

        long t1 = System.nanoTime();

        boolean connected = (mst.size() == Math.max(0, g.V() - 1));
        if (!connected && g.V() > 0) {
            return new MSTResult(mst, total, g.V(), g.E(),
                    Map.of("comparisons", comparisons, "unions", unions, "finds", finds),
                    (t1 - t0) / 1_000_000.0, false, "graph disconnected → minimum spanning forest returned");
        }
        return new MSTResult(mst, total, g.V(), g.E(),
                Map.of("comparisons", comparisons, "unions", unions, "finds", finds),
                (t1 - t0) / 1_000_000.0, true, null);
    }
}
