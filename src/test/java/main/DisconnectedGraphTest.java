
package main;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DisconnectedGraphTest {

    @Test
    void twoComponents_returnsForest_andFlagsDisconnected() {
        Graph g = new Graph(4);
        g.addEdge(0,1,1);
        g.addEdge(2,3,1);

        MSTResult pr = new PrimMST().compute(g);
        MSTResult kr = new KruskalMST().compute(g);

        assertFalse(pr.isConnected);
        assertFalse(kr.isConnected);
        assertEquals(2, pr.mstEdges.size());
        assertEquals(2, kr.mstEdges.size());
        assertEquals(2.0, pr.totalCost, 1e-9);
        assertEquals(2.0, kr.totalCost, 1e-9);
    }
}
