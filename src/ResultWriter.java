import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

public class ResultWriter {

    /**
     * Gera o nome do arquivo de saída.
     * Ex: 'teste_4x4.txt' -> 'teste_4x4.txt.dijkstra'
     * Ex: 'teste_4x4.txt' -> 'teste_4x4.txt.a.manhattan'
     * * @param inputFile Nome do arquivo de entrada (ex: teste_3x3.txt).
     * @param algorithm Nome do algoritmo (ex: dijkstra, a, gbs, bfs, dfs).
     * @param heuristic Heurística usada (ex: manhattan, euclidiana, ou null).
     * @return O nome completo do arquivo de saída.
     */
    private static String getOutputFileName(String inputFile, String algorithm, String heuristic) {
        String baseName = inputFile;
        String fileName = baseName + "." + algorithm;

        if (heuristic != null && !heuristic.isEmpty()) {
            fileName += "." + heuristic.toLowerCase(Locale.ROOT);
        }
        return fileName;
    }

    /**
     * Escreve os resultados em um arquivo padronizado.
     * * @param inputFile Nome do arquivo de entrada.
     * @param algorithmName Nome completo do algoritmo para o cabeçalho.
     * @param heuristicName Nome da heurística para o cabeçalho.
     * @param origin Coordenadas de origem.
     * @param dest Coordenadas de destino.
     * @param result O objeto SearchResult com as métricas.
     * @param fileExtension O sufixo do arquivo (ex: dijkstra, a.manhattan).
     * @throws IOException Se houver um erro de escrita.
     */
    public static void write(String inputFile, String algorithmName, String heuristicName,
                             String origin, String dest, SearchResult result, String fileExtension) throws IOException {

        String fileName = getOutputFileName(inputFile, fileExtension, null);

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            // 1. ALGORITIMO
            writer.println("ALGORITIMO: " + algorithmName);

            // 2. HEURISTICA
            writer.println("HEURISTICA: " + (heuristicName != null ? heuristicName : ""));

            // 3. ORIGEM e DESTINO
            writer.println("ORIGEM: " + origin);
            writer.println("DESTINO: " + dest);

            // 4. CAMINHO
            String path = result.found ? result.path : "";
            writer.println("CAMINHO: " + path);

            // 5. CUSTO
            String cost = result.found ? String.format(Locale.ROOT, "%.2f", result.cost) : "";
            writer.println("CUSTO: " + cost);

            // 6. NOS EXPANDIDOS
            writer.println("NOS EXPANDIDOS: " + result.expandedNodes);

            // 7. TEMPO (ms)
            writer.println("TEMPO (ms): " + String.format(Locale.ROOT, "%.2f", result.time));

        }
        System.out.println("Arquivo de saída gerado: " + fileName);
    }
}