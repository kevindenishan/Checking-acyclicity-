import java.util.*;

public class SinkElimination {

    public static boolean isAcyclic(Graph graph) {
        int n = graph.size();
        List<List<Integer>> adj = graph.getAdjList();
        int[] outDegree = Arrays.copyOf(graph.getOutDegree(), n);

        // Reverse graph (needed for updates)
        List<List<Integer>> reverse = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            reverse.add(new ArrayList<>());
        }

        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                reverse.get(v).add(u);
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        // Add all sinks initially
        for (int i = 0; i < n; i++) {
            if (outDegree[i] == 0) {
                queue.add(i);
            }
        }

        int removedCount = 0;
        List<Integer> eliminationOrder = new ArrayList<>();

        System.out.println("Checking graph using optimized sink elimination...");

        while (!queue.isEmpty()) {
            int sink = queue.poll();
            System.out.println("Found sink: " + sink);
            System.out.println("Removing sink: " + sink);
            eliminationOrder.add(sink);
            removedCount++;

            // Update predecessors
            for (int prev : reverse.get(sink)) {
                outDegree[prev]--;

                if (outDegree[prev] == 0) {
                    queue.add(prev);
                }
            }
        }

        System.out.println("Sink elimination sequence: " + eliminationOrder);

        if (removedCount == n) {
            return true;
        } else {
            System.out.println("Cycle detected (some vertices could not be removed)");
            return false;
        }
    }
}