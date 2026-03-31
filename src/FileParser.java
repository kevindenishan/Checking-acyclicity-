import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileParser {

    public static Graph readGraph(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));

        int n = Integer.parseInt(reader.readLine().trim());
        Graph graph = new Graph(n);

        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);

            graph.addEdge(u, v);
        }

        reader.close();
        return graph;
    }
}