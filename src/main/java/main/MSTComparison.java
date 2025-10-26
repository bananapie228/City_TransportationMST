package main;

public class MSTComparison {

    public static void main(String[] args) {
        // 1) Load datasets
        JSONHandler.InputData input = JSONHandler.readInput("input.json");

        JSONHandler.ResultsWrapper out = new JSONHandler.ResultsWrapper();

        for (JSONHandler.GraphDTO gspec : input.graphs) {
            Graph g = Graph.fromDTO(gspec.vertices, gspec.edges);

            PrimMST prim = new PrimMST();
            KruskalMST kruskal = new KruskalMST();

            MSTResult pr = prim.compute(g);
            MSTResult kr = kruskal.compute(g);

            // If connected, the total costs must match (within epsilon)
            if (pr.isConnected && kr.isConnected) {
                if (Math.abs(pr.totalCost - kr.totalCost) > 1e-9) {
                    throw new IllegalStateException("MST costs differ for graph " + gspec.name
                            + " prim=" + pr.totalCost + " kruskal=" + kr.totalCost);
                }
            }

            JSONHandler.ResultPerGraph row = new JSONHandler.ResultPerGraph(
                    gspec.name,
                    JSONHandler.AlgoResult.fromMST(pr),
                    JSONHandler.AlgoResult.fromMST(kr)
            );
            out.results.add(row);
        }

        // 3) Write to docs/output.json
        JSONHandler.writeResults("docs/output.json", out);

        System.out.println("Done. Results written to docs/output.json");
    }
}

