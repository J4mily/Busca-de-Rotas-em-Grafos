public class SearchResult {
    public final String path;
    public final double cost;
    public final int expandedNodes;
    public final double time;
    public final boolean found;

    public SearchResult(String path, double cost, int expandedNodes, double time, boolean found) {
        this.path = path;
        this.cost = cost;
        this.expandedNodes = expandedNodes;
        this.time = time;
        this.found = found;
    }
}