package main;

import java.util.*;

public class MSTResult {
    public final List<Edge> mstEdges;
    public final double totalCost;
    public final int vertexCount;
    public final int edgeCount;
    public final Map<String, Long> opCount;
    public final double timeMs;
    public final boolean isConnected;
    public final String note;

    public MSTResult(List<Edge> mstEdges, double totalCost, int V, int E,
                     Map<String, Long> opCount, double timeMs,
                     boolean isConnected, String note) {
        this.mstEdges = Collections.unmodifiableList(new ArrayList<>(mstEdges));
        this.totalCost = totalCost;
        this.vertexCount = V;
        this.edgeCount = E;
        this.opCount = Collections.unmodifiableMap(new LinkedHashMap<>(opCount));
        this.timeMs = timeMs;
        this.isConnected = isConnected;
        this.note = note;
    }

    public static MSTResult empty(int V, int E, double ms, boolean connected, String note) {
        return new MSTResult(List.of(), 0.0, V, E, Map.of(), ms, connected, note);
    }
}
