import java.util.*;

public class PathFinder {

    private final int[][] adjMatrix;
    private final int N_grid;
    private final int N_nodes;
    private final int[] originCoords;
    private final int[] destCoords;

    public PathFinder(int[][] adjMatrix, int N_grid, int[] originCoords, int[] destCoords) {
        this.adjMatrix = adjMatrix;
        this.N_grid = N_grid;
        this.N_nodes = N_grid * N_grid;
        this.originCoords = originCoords;
        this.destCoords = destCoords;
    }

    /** Mapeia coordenadas (r, c) para o índice da matriz i. */
    private int coordsToIndex(int r, int c) {
        if (r < 0 || r >= N_grid || c < 0 || c >= N_grid) return -1;
        return r * N_grid + c;
    }

    /** Mapeia o índice da matriz i para coordenadas (r, c). */
    private Node indexToNode(int index) {
        if (index < 0 || index >= N_nodes) return null;
        int r = index / N_grid;
        int c = index % N_grid;
        return new Node(r, c);
    }

    /** Cria uma nova instância de Node para a origem, garantindo um estado limpo. */
    private Node getCleanOriginNode() {
        return new Node(originCoords[0], originCoords[1]);
    }

    /** Cria uma nova instância de Node para o destino. */
    private Node getCleanDestNode() {
        return new Node(destCoords[0], destCoords[1]);
    }


    /**
     * Função genérica que inicializa e executa os algoritmos baseados em PriorityQueue (Dijkstra, A*, Greedy).
     * @param originNode Nó de origem limpo para esta execução.
     * @param destNode Nó de destino limpo para esta execução.
     * @param useHeuristic Define se a heurística será usada.
     * @param isAStar Define se a busca é A* (totalCost = cost + heuristic) ou Greedy (totalCost = heuristic).
     * @param heuristicType A função heurística a ser usada.
     * @return Objeto Result contendo o caminho e as métricas.
     */
    private SearchResult runCostAlgorithm(Node originNode, Node destNode, boolean useHeuristic, boolean isAStar, String heuristicType) {
        long startTime = System.currentTimeMillis();
        int expandedNodes = 0;

        Map<Node, Node> nodeMap = new HashMap<>();

        originNode.cost = 0;
        if (useHeuristic) {
            originNode.heuristic = calculateHeuristic(originNode, destNode, heuristicType);
        }
        originNode.totalCost = calculateTotalCost(originNode, isAStar);
        nodeMap.put(originNode, originNode);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(originNode);

        Node finalNode = null;

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            // Usa o nó armazenado no mapa/fila para consistência
            Node mapCurrent = nodeMap.get(current);
            if (mapCurrent.visited) continue;

            expandedNodes++;
            mapCurrent.visited = true;

            if (mapCurrent.equals(destNode)) {
                finalNode = mapCurrent;
                break;
            }

            int currentIndex = coordsToIndex(mapCurrent.row, mapCurrent.col);
            for (int neighborIndex = 0; neighborIndex < N_nodes; neighborIndex++) {
                int weight = adjMatrix[currentIndex][neighborIndex];

                if (weight > 0) {
                    Node neighbor = indexToNode(neighborIndex);

                    Node existingNeighbor = nodeMap.getOrDefault(neighbor, neighbor);

                    if (existingNeighbor.visited) continue;

                    double newCost = mapCurrent.cost + weight;

                    if (existingNeighbor == neighbor || existingNeighbor.cost > newCost) {

                        existingNeighbor.cost = newCost;
                        existingNeighbor.parent = mapCurrent;

                        if (useHeuristic) {
                            existingNeighbor.heuristic = calculateHeuristic(existingNeighbor, destNode, heuristicType);
                        }
                        existingNeighbor.totalCost = calculateTotalCost(existingNeighbor, isAStar);

                        if (nodeMap.containsKey(neighbor)) {
                            pq.remove(existingNeighbor);
                        }
                        pq.add(existingNeighbor);
                        nodeMap.put(neighbor, existingNeighbor);
                    }
                }
            }
        }

        long endTime = System.currentTimeMillis();
        double executionTimeMs = endTime - startTime;

        return new SearchResult(
                finalNode != null ? reconstructPath(finalNode) : "",
                finalNode != null ? finalNode.cost : -1.0,
                expandedNodes,
                executionTimeMs,
                finalNode != null
        );
    }

    private double calculateHeuristic(Node current, Node destination, String heuristicType) {
        if ("Manhattan".equalsIgnoreCase(heuristicType)) {
            return Heuristics.manhattanDistance(current, destination);
        } else if ("Euclidiana".equalsIgnoreCase(heuristicType)) {
            return Heuristics.euclideanDistance(current, destination);
        }
        return 0;
    }

    private double calculateTotalCost(Node node, boolean isAStar) {
        return isAStar ? (node.cost + node.heuristic) : node.heuristic;
    }

    private String reconstructPath(Node finalNode) {
        LinkedList<String> path = new LinkedList<>();
        Node current = finalNode;
        while (current != null) {
            path.addFirst(current.toString());
            current = current.parent;
        }
        return String.join(" -> ", path);
    }

    public SearchResult runDijkstra() {
        Node origin = getCleanOriginNode();
        Node dest = getCleanDestNode();
        return runCostAlgorithm(origin, dest, false, true, null);
    }

    public SearchResult runAStarManhattan() {
        Node origin = getCleanOriginNode();
        Node dest = getCleanDestNode();
        return runCostAlgorithm(origin, dest, true, true, "Manhattan");
    }

    public SearchResult runAStarEuclidiana() {
        Node origin = getCleanOriginNode();
        Node dest = getCleanDestNode();
        return runCostAlgorithm(origin, dest, true, true, "Euclidiana");
    }

    public SearchResult runGreedyManhattan() {
        Node origin = getCleanOriginNode();
        Node dest = getCleanDestNode();
        return runCostAlgorithm(origin, dest, true, false, "Manhattan");
    }

    public SearchResult runGreedyEuclidiana() {
        Node origin = getCleanOriginNode();
        Node dest = getCleanDestNode();
        return runCostAlgorithm(origin, dest, true, false, "Euclidiana");
    }

    /**
     * Função genérica para BFS e DFS.
     * @param originNode Nó de origem limpo para esta execução.
     * @param destNode Nó de destino limpo para esta execução.
     * @param useQueue Se verdadeiro, usa Queue (FIFO) para BFS. Se falso, usa Stack (LIFO) para DFS.
     * @return Objeto SearchResult contendo o caminho e as métricas.
     */
    private SearchResult runSimpleSearch(Node originNode, Node destNode, boolean useQueue) {
        long startTime = System.currentTimeMillis();
        int expandedNodes = 0;

        Deque<Node> frontier = new LinkedList<>();
        Map<Node, Node> nodeMap = new HashMap<>();

        originNode.cost = 0;
        frontier.add(originNode);
        nodeMap.put(originNode, originNode);

        Node finalNode = null;

        while (!frontier.isEmpty()) {
            Node current;
            if (useQueue) {
                current = frontier.pollFirst(); // BFS: Fila (FIFO)
            } else {
                current = frontier.pollFirst(); // DFS: Pilha (LIFO)
            }

            Node mapCurrent = nodeMap.get(current);

            if (mapCurrent.visited) continue;

            expandedNodes++;
            mapCurrent.visited = true;

            if (mapCurrent.equals(destNode)) {
                finalNode = mapCurrent;
                break;
            }

            int currentIndex = coordsToIndex(mapCurrent.row, mapCurrent.col);

            for (int neighborIndex = 0; neighborIndex < N_nodes; neighborIndex++) {
                int weight = adjMatrix[currentIndex][neighborIndex];

                if (weight > 0) {
                    Node neighbor = indexToNode(neighborIndex);

                    Node existingNeighbor = nodeMap.getOrDefault(neighbor, null);

                    if (existingNeighbor != null) {
                        if (existingNeighbor.visited || frontier.contains(existingNeighbor)) {
                            continue;
                        }
                    }

                    if (existingNeighbor == null) {

                        double newCost = mapCurrent.cost + weight;
                        neighbor.cost = newCost;
                        neighbor.parent = mapCurrent;

                        if (useQueue) {
                            frontier.addLast(neighbor); // Fila (BFS)
                        } else {
                            frontier.addFirst(neighbor); // Pilha (DFS)
                        }
                        nodeMap.put(neighbor, neighbor); // Adiciona ao mapa
                    }
                }
            }
        }

        long endTime = System.currentTimeMillis();
        double executionTimeMs = endTime - startTime;

        return new SearchResult(
                finalNode != null ? reconstructPath(finalNode) : "",
                finalNode != null ? finalNode.cost : -1.0,
                expandedNodes,
                executionTimeMs,
                finalNode != null
        );
    }

    /** Executa a Busca em Largura (BFS). */
    public SearchResult runBFS() {
        Node origin = getCleanOriginNode();
        Node dest = getCleanDestNode();
        return runSimpleSearch(origin, dest, true);
    }

    /** Executa a Busca em Profundidade (DFS). */
    public SearchResult runDFS() {
        Node origin = getCleanOriginNode();
        Node dest = getCleanDestNode();
        return runSimpleSearch(origin, dest, false);
    }
}