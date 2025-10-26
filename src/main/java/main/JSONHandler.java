package main;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

public class JSONHandler {

    // ---------- INPUT DTOs ----------
    public static class InputData { public List<GraphDTO> graphs; }
    public static class GraphDTO {
        public String name;
        public int vertices;
        public List<EdgeDTO> edges;
    }
    public static class EdgeDTO {
        public int source;
        public int destination;
        public double weight;
    }

    // ---------- OUTPUT DTOs ----------
    public static class ResultsWrapper { public List<ResultPerGraph> results = new ArrayList<>(); }

    public static class ResultPerGraph {
        public String graph_name;
        public AlgoResult prim;
        public AlgoResult kruskal;

        public ResultPerGraph() {}
        public ResultPerGraph(String name, AlgoResult p, AlgoResult k) {
            this.graph_name = name; this.prim = p; this.kruskal = k;
        }
    }

    public static class AlgoResult {
        public List<EdgeDTO> mst_edges;
        public double total_cost;
        public int vertex_count;
        public int edge_count;
        public Map<String, Long> operation_count;
        public double time_ms;
        @JsonInclude(JsonInclude.Include.NON_NULL)
        public Boolean is_connected;
        @JsonInclude(JsonInclude.Include.NON_NULL)
        public String note;

        public static AlgoResult fromMST(MSTResult r) {
            AlgoResult a = new AlgoResult();
            a.mst_edges = r.mstEdges.stream().map(e -> {
                EdgeDTO d = new EdgeDTO();
                d.source = e.u; d.destination = e.v; d.weight = e.weight;
                return d;
            }).collect(Collectors.toList());
            a.total_cost = r.totalCost;
            a.vertex_count = r.vertexCount;
            a.edge_count = r.edgeCount;
            a.operation_count = r.opCount;
            a.time_ms = r.timeMs;
            a.is_connected = r.isConnected;
            a.note = r.note;
            return a;
        }
    }

    private static final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    public static InputData readInput(String resourcePath) {
        try (InputStream in = JSONHandler.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) throw new IllegalStateException("Could not find resource: " + resourcePath);
            return mapper.readValue(in, InputData.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read input json: " + e.getMessage(), e);
        }
    }

    public static void writeResults(String outPath, ResultsWrapper wrapper) {
        try {
            File f = new File(outPath);
            f.getParentFile().mkdirs();
            mapper.writeValue(f, wrapper);
        } catch (Exception e) {
            throw new RuntimeException("Failed to write output json: " + e.getMessage(), e);
        }
    }

    public static class ResultRow extends ResultPerGraph {
        public ResultRow(String name, AlgoResult algoResult, AlgoResult algoResult1) {
        }
    }
}
