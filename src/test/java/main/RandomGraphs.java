package main;

import java.util.*;

public class RandomGraphs {
    private static final Random RNG = new Random(42);


    public static Graph connectedGraph(int V, double density, int minW, int maxW) {
        if (V < 2) V = 2;
        density = Math.max(0.0, Math.min(1.0, density));
        Graph g = new Graph(V);

        // 1) ensure connectivity via random spanning tree
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < V; i++) order.add(i);
        Collections.shuffle(order, RNG);
        for (int i = 1; i < V; i++) {
            int u = order.get(i);
            int v = order.get(RNG.nextInt(i));
            g.addEdge(u, v, rand(minW, maxW));
        }


        // 2) add random edges until target count by density
        int target = expectedEdges(V, density);
        Set<Long> seen = new HashSet<>();
        for (Edge e : g.getEdges()) seen.add(key(e.u, e.v));
        while (g.getEdges().size() < target) {
            int u = RNG.nextInt(V), v = RNG.nextInt(V);
            if (u == v) continue;
            long k = key(u, v);
            if (seen.contains(k)) continue;
            seen.add(k);
            g.addEdge(u, v, rand(minW, maxW));
        }
        return g;
    }

    public static int expectedEdges(int V, double density) {
        int max = V * (V - 1) / 2;
        return Math.max(V - 1, (int)Math.round(density * max));
    }

    private static int rand(int a, int b) { return a + RNG.nextInt(Math.max(1, b - a + 1)); }
    private static long key(int a, int b) { int u = Math.min(a, b), v = Math.max(a, b); return (((long)u) << 32) ^ v; }
}