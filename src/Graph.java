import java.util.ArrayList;
import java.util.List;

public class Graph {
    private final int n;
    private final List<List<Integer>> adjList;
    private final int[] outDegree;

    public Graph(int n) {
        this.n = n;
        this.adjList = new ArrayList<>();
        this.outDegree = new int[n];

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addEdge(int from, int to) {
        adjList.get(from).add(to);
        outDegree[from]++;
    }

    public int size() {
        return n;
    }

    public List<List<Integer>> getAdjList() {
        return adjList;
    }

    public int[] getOutDegree() {
        return outDegree;
    }
}