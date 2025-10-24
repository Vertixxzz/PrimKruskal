The goal of this work is to optimize a city’s transportation network by selecting a set of roads that connects all districts at the minimum total construction cost. The network is represented as a weighted undirected graph, where vertices are city districts, edges are possible roads, and weights represent construction costs. Two classical algorithms for finding a Minimum Spanning Tree (MST) were implemented and compared: Prim’s algorithm and Kruskal’s algorithm.

The program reads graph data from a JSON file and builds a corresponding graph structure. Both Prim’s and Kruskal’s algorithms are applied to each graph to find the MST.
For each algorithm, the following information is recorded:

the list of edges forming the MST

the total cost of the MST

the number of vertices and edges in the original graph

the number of basic operations performed during the algorithm

the execution time in milliseconds

All results are saved to an output JSON file and summarized in a separate text report.

Both algorithms produced identical total MST costs for all tested graphs, which confirms the correctness of both implementations.
For the given small test cases, Kruskal’s algorithm completed faster and performed fewer operations than Prim’s algorithm. This is consistent with the theoretical expectation that Kruskal is better suited for sparse graphs with fewer edges.

Both algorithms are correct and always produce the same minimum total cost, although their internal structure of the resulting tree may differ.
Kruskal’s algorithm sorts all edges first and then joins components using a union-find data structure. This approach works efficiently when the number of edges is relatively small compared to the number of possible connections.
Prim’s algorithm builds the tree gradually by adding the smallest edge that connects a new vertex. It performs well on dense graphs where the number of edges is close to the maximum possible.
In terms of implementation, Kruskal’s algorithm is conceptually simpler, while Prim’s algorithm requires careful handling of priority queues for good performance.


Both algorithms were implemented correctly and produced the same total MST cost.

Kruskal’s algorithm was faster and used fewer operations on the given input data.

Prim’s algorithm can be more efficient for dense graphs.

Kruskal’s algorithm performs better for sparse graphs.

The choice between the two depends mainly on the graph’s density and how the graph is stored in memory.
