public class Node implements Comparable<Node> {
    public int row;
    public int col;
    public double cost = Double.MAX_VALUE;
    public double heuristic = 0;
    public double totalCost = Double.MAX_VALUE;
    public Node parent = null;
    public boolean visited = false;

    public Node(int row, int col) {
        this.row = row;
        this.col = col;
    }

    @Override
    public String toString() {
        return "(" + row + "," + col + ")";
    }

    @Override
    public int compareTo(Node other) {
        return Double.compare(this.totalCost, other.totalCost);
    }

    @Override
    public int hashCode() {
        return row * 31 + col;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Node node = (Node) obj;
        return row == node.row && col == node.col;
    }
}