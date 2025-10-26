package main;
import java.util.Objects;

public class Edge {
    public final int u;       // one endpoint
    public final int v;       // other endpoint
    public final double weight;

    public Edge(int u, int v, double weight) {
        if (u < 0 || v < 0) throw new IllegalArgumentException("vertex id must be >= 0");
        this.u = u;
        this.v = v;
        this.weight = weight;
    }

    public int other(int x) {
        if (x == u) return v;
        if (x == v) return u;
        throw new IllegalArgumentException("vertex " + x + " is not incident to edge (" + u + "," + v + ")");
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Edge)) return false;
        Edge e = (Edge) o;
        // undirected equality ignoring order of endpoints
        return ((u == e.u && v == e.v) || (u == e.v && v == e.u))
                && Math.abs(weight - e.weight) < 1e-12;
    }

    @Override public int hashCode() {
        int a = Math.min(u, v), b = Math.max(u, v);
        return Objects.hash(a, b, Math.round(weight * 1e9));
    }

    @Override public String toString() {
        return "(" + u + "-" + v + ", w=" + weight + ")";
    }
}
