
package main;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimKruskalConsistencyTest {

    @Test
    void triangleGraph_sameCost() {
        Graph g = new Graph(3);
        g.addEdge(0,1,1);
        g.addEdge(1,2,2);
        g.addEdge(0,2,5);

        MSTResult pr = new PrimMST().compute(g);
        MSTResult kr = new KruskalMST().compute(g);

        assertTrue(pr.isConnected);
        assertTrue(kr.isConnected);
        assertEquals(2, pr.mstEdges.size());
        assertEquals(2, kr.mstEdges.size());
        assertEquals(pr.totalCost, kr.totalCost, 1e-9);
        assertEquals(3, pr.vertexCount);
        assertEquals(3, kr.vertexCount);
    }
}
