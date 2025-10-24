import java.util.*;

public final class JsonModels {
    public static final class InputEdge { public String from; public String to; public double weight; }
    public static final class InputGraph { public int id; public java.util.List<String> nodes; public java.util.List<InputEdge> edges; }
    public static final class InputRoot { public java.util.List<InputGraph> graphs; }
    public static final class OutputEdge { public String from; public String to; public double weight; }
    public static final class Algo { public java.util.List<OutputEdge> mst_edges; public double total_cost; public long operations; public double time_ms; }
    public static final class OutputItem { public int graph_id; public int vertices; public int edges; public Algo prim; public Algo kruskal; }
    public static final class OutputRoot { public java.util.List<OutputItem> results; }
}