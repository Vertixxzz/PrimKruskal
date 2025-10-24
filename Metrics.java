public final class Metrics {
    private long ops;
    private long t0;
    private double ms;
    public void start() { t0 = System.nanoTime(); }
    public void inc() { ops++; }
    public void add(long k) { ops += k; }
    public void stop() { ms = (System.nanoTime() - t0) / 1_000_000.0; }
    public long operations() { return ops; }
    public double timeMs() { return ms; }
}