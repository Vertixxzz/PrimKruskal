public final class Edge implements Comparable<Edge> {
    public final String from;
    public final String to;
    public final double weight;
    public Edge(String from, String to, double weight) { this.from = from; this.to = to; this.weight = weight; }
    @Override public int compareTo(Edge o) { int c = Double.compare(this.weight, o.weight); if (c != 0) return c; c = this.from.compareTo(o.from); if (c != 0) return c; return this.to.compareTo(o.to); }
}