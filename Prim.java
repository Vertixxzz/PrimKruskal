import java.util.*;

public final class Prim {
    public static Result run(Graph g) {
        Metrics m = new Metrics();
        m.start();
        Map<String, Double> best = new HashMap<>();
        Map<String, Edge> parent = new HashMap<>();
        Set<String> used = new HashSet<>();
        for (String v : g.nodes()) best.put(v, Double.POSITIVE_INFINITY);
        String start = g.nodes().get(0);
        best.put(start, 0.0);
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(best::get));
        pq.add(start);
        while (!pq.isEmpty()) {
            String u = pq.poll();
            if (!used.add(u)) continue;
            m.inc();
            for (Edge e : g.neighbors(u)) {
                m.inc();
                if (!used.contains(e.to) && e.weight < best.get(e.to)) {
                    best.put(e.to, e.weight);
                    parent.put(e.to, new Edge(e.from, e.to, e.weight));
                    pq.remove(e.to);
                    pq.add(e.to);
                }
            }
        }
        List<Edge> mst = new ArrayList<>();
        double cost = 0.0;
        for (String v : g.nodes()) {
            if (v.equals(start)) continue;
            Edge pe = parent.get(v);
            if (pe != null) { mst.add(pe); cost += pe.weight; }
        }
        mst.sort(Edge::compareTo);
        m.stop();
        return new Result(mst, cost, m);
    }
}