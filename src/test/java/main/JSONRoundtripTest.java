
package main;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JSONRoundtripTest {
    @Test
    void readInput_runsAlgorithms_andWritesOutput() {
        JSONHandler.InputData input = JSONHandler.readInput("input.json");
        assertNotNull(input);
        assertNotNull(input.graphs);
        JSONHandler.ResultsWrapper out = new JSONHandler.ResultsWrapper();
        for (JSONHandler.GraphDTO gspec : input.graphs) {
            Graph g = Graph.fromDTO(gspec.vertices, gspec.edges);
            MSTResult pr = new PrimMST().compute(g);
            MSTResult kr = new KruskalMST().compute(g);
            out.results.add(new JSONHandler.ResultRow(
                gspec.name, JSONHandler.AlgoResult.fromMST(pr), JSONHandler.AlgoResult.fromMST(kr)
            ));
        }
        // Should serialize without throwing:
        JSONHandler.writeResults("docs/output.json", out);
    }
}
