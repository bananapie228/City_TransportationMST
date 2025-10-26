package main;
import java.util.*;

public class Graph {
    private final int V;
    private int E;
    private final List<Edge> edges = new ArrayList<>();
    private final List<List<Edge>> adj;

    public Graph(int V) {
        if (V < 0) throw new IllegalArgumentException("V < 0");
        this.V = V;
        this.adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
    }




    public void addEdge(int u, int v, double w) {
        Edge e = new Edge(u, v, w);
        edges.add(e);
        adj.get(u).add(e);
        adj.get(v).add(e);
        E++;
    }


    public int V() { return V; }
    public int E() { return E; }
    public List<Edge> getEdges() { return edges; }
    public List<Edge> adj(int u) { return Collections.unmodifiableList(adj.get(u)); }

    /** BFS connectivity check (undirected). */
    public boolean isConnected() {
        if (V == 0) return true;
        boolean[] vis = new boolean[V];
        Deque<Integer> dq = new ArrayDeque<>();
        dq.add(0); vis[0] = true;
        int seen = 1;
        while (!dq.isEmpty()) {
            int u = dq.removeFirst();
            for (Edge e : adj(u)) {
                int v = e.other(u);
                if (!vis[v]) { vis[v] = true; seen++; dq.addLast(v); }
            }
        }
        return seen == V;
    }

    /** Helper to build from DTO edges list. */
    public static Graph fromDTO(int vertices, List<JSONHandler.EdgeDTO> dtoEdges) {
        Graph g = new Graph(vertices);
        for (JSONHandler.EdgeDTO ed : dtoEdges) g.addEdge(ed.source, ed.destination, ed.weight);
        return g;
    }
}
