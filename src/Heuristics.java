public class Heuristics {

    /**
     * Calcula a Distância de Manhattan (taxicab distance).
     * h(n) = |r1 - r2| + |c1 - c2|
     * É uma heurística admissível e consistente em grids com custos uniformes.
     * * @param node1 Nó inicial (atual)
     * @param node2 Nó final (destino)
     * @return O valor da heurística (double)
     */
    public static double manhattanDistance(Node node1, Node node2) {
        int r1 = node1.row;
        int c1 = node1.col;
        int r2 = node2.row;
        int c2 = node2.col;

        return Math.abs(r1 - r2) + Math.abs(c1 - c2);
    }

    /**
     * Calcula a Distância Euclidiana (straight-line distance).
     * h(n) = sqrt((r1 - r2)^2 + (c1 - c2)^2)
     * É a distância mais curta 'em linha reta' entre dois pontos.
     * * @param node1 Nó inicial (atual)
     * @param node2 Nó final (destino)
     * @return O valor da heurística (double)
     */
    public static double euclideanDistance(Node node1, Node node2) {
        int r1 = node1.row;
        int c1 = node1.col;
        int r2 = node2.row;
        int c2 = node2.col;

        double rSquared = Math.pow(r1 - r2, 2);
        double cSquared = Math.pow(c1 - c2, 2);

        return Math.sqrt(rSquared + cSquared);
    }
}