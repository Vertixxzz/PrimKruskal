import com.google.gson.*;
import java.nio.file.*;
import java.util.*;

public class Main {

    private static Graph toGraph(JsonModels.InputGraph g) {
        List<Edge> es = new ArrayList<>();
        for (JsonModels.InputEdge e : g.edges)
            es.add(new Edge(e.from, e.to, e.weight));
        return new Graph(g.nodes, es);
    }

    private static JsonModels.Algo toAlgo(Result r) {
        JsonModels.Algo a = new JsonModels.Algo();
        a.mst_edges = new ArrayList<>();
        for (Edge e : r.mst) {
            JsonModels.OutputEdge oe = new JsonModels.OutputEdge();
            oe.from = e.from;
            oe.to = e.to;
            oe.weight = e.weight;
            a.mst_edges.add(oe);
        }
        a.total_cost = r.totalCost;
        a.operations = r.metrics.operations();
        a.time_ms = r.metrics.timeMs();
        return a;
    }

    public static void main(String[] args) throws Exception {
        String in = args.length > 0 ? args[0] : "ass_3_input.json";
        String out = args.length > 1 ? args[1] : "ass_3_output.json";

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonModels.InputRoot input =
                gson.fromJson(Files.readString(Path.of(in)), JsonModels.InputRoot.class);
        JsonModels.OutputRoot output = new JsonModels.OutputRoot();
        output.results = new ArrayList<>();

        for (JsonModels.InputGraph g : input.graphs) {
            Graph gr = toGraph(g);
            Result rp = Prim.run(gr);
            Result rk = Kruskal.run(gr);

            JsonModels.OutputItem item = new JsonModels.OutputItem();
            item.graph_id = g.id;
            item.vertices = gr.nodes().size();
            item.edges = gr.edges().size();
            item.prim = toAlgo(rp);
            item.kruskal = toAlgo(rk);

            output.results.add(item);
        }

        Files.writeString(Path.of(out), gson.toJson(output));
        System.out.println("Saved to " + out);
        ReportBuilder.generate(out, "ass_3_report.md");
    }
}