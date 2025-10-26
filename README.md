## Minimum Spanning Tree: Prim vs Kruskal

This project compares two classic algorithms for finding the Minimum Spanning Tree (MST): Prim’s algorithm and Kruskal’s algorithm.
It measures and visualizes their performance on randomly generated graphs with varying sizes and densities.

The project is written in Java using Maven and includes automated performance tests that produce both charts and data files.

## Overview

The goal is to connect all vertices (representing city districts) with the smallest possible total edge weight — essentially, the cheapest network of roads that keeps every district reachable.

Two MST algorithms are implemented and tested:

Prim’s Algorithm – grows the MST by always choosing the smallest connecting edge.

Kruskal’s Algorithm – sorts all edges and adds the smallest ones without forming cycles.

Both algorithms produce the same MST weight but can differ in runtime depending on the graph structure.

## Project Structure
` src/
 ├── main/java/main/
 │    ├── Graph.java
 │    ├── Edge.java
 │    ├── PrimMST.java
 │    ├── KruskalMST.java
 │    ├── UnionFind.java
 │    ├── MSTComparison.java
 │    └── JSONHandler.java
 │
 └── test/java/main/
      ├── ChartPlotter.java
      ├── RandomGraphs.java
      ├── TheoryFit.java
      ├── PerformanceTheoryOverlayTest.java
      └── PerformanceCSVTest.java 
`
## Implementation Details
## Prim’s Algorithm

Starts with one vertex and grows the MST by repeatedly selecting the smallest edge connected to the current tree.

Implemented using an adjacency list and a priority queue.

Time Complexity: O(E log V)

Space Complexity: O(V + E)

## Kruskal’s Algorithm

Sorts all edges by weight and adds them one by one using a Disjoint Set (Union-Find) to avoid cycles.

Time Complexity: O(E log E)

Space Complexity: O(E)

Graph Generation

The test suite includes a random graph generator that:

Ensures the graph is connected.

Supports adjustable vertex count and density (0.0–1.0).

Assigns random integer weights between 1 and 100.

Each test run generates multiple graphs to average out runtime variations.

## Running the Project
Requirements

Java 17 or higher

Maven 3.8+

(Optional) IntelliJ IDEA for IDE integration

Build and Run

From the project root:

mvn clean test -Dtest=PerformanceTheoryOverlayTest


Output

PNG charts are saved in:

docs/plots/runtime_vs_vertices_overlay.png
docs/plots/runtime_vs_density_overlay.png


## Results Summary
Runtime vs Number of Vertices

Prim’s algorithm scales roughly as O(E log V).

Kruskal’s algorithm scales as O(E log E).

For smaller graphs, Prim tends to run faster.

For larger graphs, runtimes are comparable.

## Runtime vs Density

As density increases, both runtimes grow.

Kruskal’s algorithm slows down faster because the number of edges increases and sorting dominates.

Observations

Both algorithms always produce the same MST total weight.

Prim’s performs better on denser graphs, while Kruskal’s is more efficient on sparse graphs.

The theoretical time complexities closely match the measured results.

The tests automatically scale and plot theory lines alongside measured data.

## Files of Interest
File	Purpose
PerformanceTheoryOverlayTest.java	Measures and plots runtimes
ChartPlotter.java	Handles chart generation (JFreeChart)
RandomGraphs.java	Builds connected test graphs
TheoryFit.java	Scales theory curves for chart comparison

