import com.google.gson.*;
import java.nio.file.*;
import java.util.*;
import java.io.*;

public class ReportBuilder {

    public static void generate(String jsonFile, String reportFile) throws Exception {
        Gson gson = new Gson();
        String content = Files.readString(Path.of(jsonFile));
        JsonObject root = gson.fromJson(content, JsonObject.class);
        JsonArray results = root.getAsJsonArray("results");

        StringBuilder sb = new StringBuilder();
        sb.append("# City Transportation Network Optimization Report\n\n");
        sb.append("This report compares Prim's and Kruskal's algorithms for building a Minimum Spanning Tree.\n\n");
        sb.append("| Graph ID | Vertices | Edges | Prim Cost | Kruskal Cost | Prim Time (ms) | Kruskal Time (ms) | Prim Ops | Kruskal Ops |\n");
        sb.append("|-----------|-----------|-------|------------|---------------|----------------|-------------------|-----------|--------------|\n");

        for (JsonElement e : results) {
            JsonObject g = e.getAsJsonObject();
            int id = g.get("graph_id").getAsInt();
            int v = g.get("vertices").getAsInt();
            int ed = g.get("edges").getAsInt();
            JsonObject prim = g.getAsJsonObject("prim");
            JsonObject kruskal = g.getAsJsonObject("kruskal");
            double primCost = prim.get("total_cost").getAsDouble();
            double kruskalCost = kruskal.get("total_cost").getAsDouble();
            double primTime = prim.get("time_ms").getAsDouble();
            double kruskalTime = kruskal.get("time_ms").getAsDouble();
            long primOps = prim.get("operations").getAsLong();
            long kruskalOps = kruskal.get("operations").getAsLong();

            sb.append(String.format("| %d | %d | %d | %.2f | %.2f | %.3f | %.3f | %d | %d |\n",
                    id, v, ed, primCost, kruskalCost, primTime, kruskalTime, primOps, kruskalOps));
        }

        Files.writeString(Path.of(reportFile), sb.toString());
        System.out.println("Report saved to " + reportFile);
    }
}