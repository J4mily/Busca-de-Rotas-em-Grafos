import java.io.IOException;

public class MeuPrograma {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Uso: java MeuPrograma <arquivo_entrada> <origem \"r,c\"> <destino \"r,c\">");
            return;
        }

        String inputFile = args[0];
        String originCoordStr = args[1].replaceAll("\"", "");
        String destCoordStr = args[2].replaceAll("\"", "");

        GraphReader reader;
        try {
            reader = new GraphReader(inputFile);
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
            return;
        }

        int[] origin = parseCoords(originCoordStr);
        int[] dest = parseCoords(destCoordStr);

        if (origin == null || dest == null) {
            System.err.println("Formato de coordenadas inválido. Use \"r,c\".");
            return;
        }

        System.out.println("Iniciando busca para 6 algoritmos...");
        PathFinder pf = new PathFinder(reader.adjacencyMatrix, reader.N, origin, dest);

        String originOutput = "(" + origin[0] + "," + origin[1] + ")";
        String destOutput = "(" + dest[0] + "," + dest[1] + ")";

        try {
            // 2.1 Dijkstra
            SearchResult resDijkstra = pf.runDijkstra();
            ResultWriter.write(inputFile, "DIJKSTRA", null, originOutput, destOutput, resDijkstra, "dijkstra");

            // 2.2 A* Manhattan
            SearchResult resAStarManhattan = pf.runAStarManhattan();
            ResultWriter.write(inputFile, "A*", "Manhattan", originOutput, destOutput, resAStarManhattan, "a.manhattan");

            // 2.3 A* Euclidiana
            SearchResult resAStarEuclidiana = pf.runAStarEuclidiana();
            ResultWriter.write(inputFile, "A*", "Euclidiana", originOutput, destOutput, resAStarEuclidiana, "a.euclidiana");

            // 2.4 Greedy Best-First-Search Manhattan
            SearchResult resGBSManhattan = pf.runGreedyManhattan();
            ResultWriter.write(inputFile, "GREEDY BEST-FIRST-SEARCH", "Manhattan", originOutput, destOutput, resGBSManhattan, "gbs.manhattan");

            // 2.5 Greedy Best-First-Search Euclidiana
            SearchResult resGBSEuclidiana = pf.runGreedyEuclidiana();
            ResultWriter.write(inputFile, "GREEDY BEST-FIRST-SEARCH", "Euclidiana", originOutput, destOutput, resGBSEuclidiana, "gbs.euclidiana");

            // 2.6 BFS (Busca em Largura)
            SearchResult resBFS = pf.runBFS();
            ResultWriter.write(inputFile, "BFS", null, originOutput, destOutput, resBFS, "bfs");

            // 2.7 DFS (Busca em Profundidade)
            SearchResult resDFS = pf.runDFS();
            ResultWriter.write(inputFile, "DFS", null, originOutput, destOutput, resDFS, "dfs");


        } catch (IOException e) {
            System.err.println("Erro ao escrever o arquivo de saída: " + e.getMessage());
        }
    }

    private static int[] parseCoords(String coordStr) {
        try {
            String[] parts = coordStr.split(",");
            if (parts.length != 2) return null;
            int r = Integer.parseInt(parts[0].trim());
            int c = Integer.parseInt(parts[1].trim());
            return new int[]{r, c};
        } catch (NumberFormatException e) {
            return null;
        }
    }
}