import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GraphReader {
    public int[][] adjacencyMatrix;
    public int N;
    public int N_nodes;

    public GraphReader(String filePath) throws IOException {
        readGraphFromFile(filePath);
    }

    private void readGraphFromFile(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line.trim().replaceAll(" +", " "));
                }
            }
        }

        if (lines.isEmpty()) {
            throw new IOException("Arquivo de entrada vazio.");
        }

        N_nodes = lines.size();

        N = (int) Math.sqrt(N_nodes);

        if (N * N != N_nodes) {
            throw new IOException("A matriz de adjacências (N_nodes x N_nodes) não corresponde a uma grade quadrada (N x N).");
        }

        adjacencyMatrix = new int[N_nodes][N_nodes];

        for (int i = 0; i < N_nodes; i++) {
            String[] values = lines.get(i).split(" ");

            if (values.length != N_nodes) {
                throw new IOException("A matriz de adjacências não é quadrada (número de colunas difere do número de linhas).");
            }

            for (int j = 0; j < N_nodes; j++) {
                try {
                    adjacencyMatrix[i][j] = Integer.parseInt(values[j]);
                } catch (NumberFormatException e) {
                    throw new IOException("Erro ao ler valor inteiro na linha " + (i + 1) + ", coluna " + (j + 1) + ".");
                }
            }
        }
    }
}