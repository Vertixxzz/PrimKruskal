import java.util.*;

public final class Graph {
    private final List<String> nodes;
    private final List<Edge> edges;
    private final Map<String, List<Edge>> adj;


    public Graph(List<String> nodes, List<Edge> edges) {
        this.nodes = List.copyOf(nodes);
        this.edges = List.copyOf(edges);
        this.adj = new HashMap<>();
        for (String v : this.nodes) adj.put(v, new ArrayList<>());
        for (Edge e : this.edges) {
            adj.get(e.from).add(new Edge(e.from, e.to, e.weight));
            adj.get(e.to).add(new Edge(e.to, e.from, e.weight));
        }
    }
    public List<String> nodes() { return nodes; }
    public List<Edge> edges() { return edges; }
    public List<Edge> neighbors(String v) { return adj.getOrDefault(v, List.of()); }
}