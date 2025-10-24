import java.util.*;

public final class Kruskal {
    private static final class UF {
        private final Map<String, String> p = new HashMap<>();
        private final Map<String, Integer> r = new HashMap<>();
        void make(String x) { p.put(x, x); r.put(x, 0); }
        String find(String x) { if (!p.get(x).equals(x)) p.put(x, find(p.get(x))); return p.get(x); }
        void union(String a, String b) { a = find(a); b = find(b); if (a.equals(b)) return; int ra = r.get(a), rb = r.get(b); if (ra < rb) p.put(a, b); else if (ra > rb) p.put(b, a); else { p.put(b, a); r.put(a, ra + 1); } }
    }
    public static Result run(Graph g) {
        Metrics m = new Metrics();
        m.start();
        List<Edge> es = new ArrayList<>(g.edges());
        es.sort(Edge::compareTo);
        m.add(es.size());
        UF uf = new UF();
        for (String v : g.nodes()) uf.make(v);
        List<Edge> mst = new ArrayList<>();
        double cost = 0.0;
        for (Edge e : es) {
            m.inc();
            String a = uf.find(e.from), b = uf.find(e.to);
            if (!a.equals(b)) { uf.union(a, b); mst.add(e); cost += e.weight; if (mst.size() == g.nodes().size() - 1) break; }
        }
        m.stop();
        return new Result(mst, cost, m);
    }
}
