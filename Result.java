import java.util.*;

public final class Result {
    public final java.util.List<Edge> mst;
    public final double totalCost;
    public final Metrics metrics;
    public Result(List<Edge> mst, double totalCost, Metrics metrics) { this.mst = mst; this.totalCost = totalCost; this.metrics = metrics; }
}