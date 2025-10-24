# City Transportation Network Optimization Report

This report compares Prim's and Kruskal's algorithms for building a Minimum Spanning Tree.

| Graph ID | Vertices | Edges | Prim Cost | Kruskal Cost | Prim Time (ms) | Kruskal Time (ms) | Prim Ops | Kruskal Ops |
|-----------|-----------|-------|------------|---------------|----------------|-------------------|-----------|--------------|
| 1 | 5 | 7 | 16,00 | 16,00 | 3,602 | 0,938 | 19 | 12 |
| 2 | 4 | 5 | 6,00 | 6,00 | 0,148 | 0,077 | 14 | 8 |

## Observations
- Both algorithms produce the same total MST cost (as expected).
- Prim tends to perform better on dense graphs (more edges per vertex).
- Kruskal is usually faster on sparse graphs, especially with a good sorting implementation.
- For very large graphs, efficiency depends on the data structures (priority queue vs. union-find).
