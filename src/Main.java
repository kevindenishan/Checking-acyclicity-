import java.io.File;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String basePath = "Benchmarks";

        File baseFolder = new File(basePath);

        if (!baseFolder.exists()) {
            System.out.println("Benchmarks folder not found.");
            return;
        }

        File[] acyclicFiles = getSortedFiles(new File(baseFolder, "acyclic"));
        File[] cyclicFiles = getSortedFiles(new File(baseFolder, "cyclic"));

        if (acyclicFiles == null || cyclicFiles == null) {
            System.out.println("Error loading benchmark files.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        int aIndex = 0;
        int cIndex = 0;
        int batchSize = 5;

        String current = "acyclic";

        while (true) {
            if (current.equals("acyclic")) {
                if (aIndex >= acyclicFiles.length) {
                    System.out.println("All acyclic done.");
                    current = "cyclic";
                    continue;
                }
                aIndex = processBatch(acyclicFiles, aIndex, batchSize, "acyclic");
            } else {
                if (cIndex >= cyclicFiles.length) {
                    System.out.println("All cyclic done.");
                    current = "acyclic";
                    continue;
                }
                cIndex = processBatch(cyclicFiles, cIndex, batchSize, "cyclic");
            }

            System.out.print("\nEnter y (continue), c (change folder), n (stop): ");
            String ans = scanner.nextLine().trim().toLowerCase();

            if (ans.equals("n")) {
                System.out.println("Program stopped.");
                break;
            }

            if (ans.equals("c")) {
                current = current.equals("acyclic") ? "cyclic" : "acyclic";
            }
        }

        scanner.close();
    }

    private static int processBatch(File[] files, int start, int batchSize, String name) {
        int end = Math.min(start + batchSize, files.length);

        for (int i = start; i < end; i++) {
            File file = files[i];

            try {
                System.out.println("\n========================================");
                System.out.println("Processing Benchmark: " + file.getName());
                System.out.println("========================================");

                Graph graph = FileParser.readGraph(file.getPath());
                boolean result = SinkElimination.isAcyclic(graph);

                System.out.println("Final Answer:");
                System.out.println(result ? "YES" : "NO");

            } catch (Exception e) {
                System.out.println("Error processing: " + file.getName());
            }
        }
        String firstFile = files[start].getName();
        String lastFile = files[end - 1].getName();

        System.out.println("\n----------------------------------------");
        System.out.println("Completed benchmarks in folder: " + name);
        System.out.println("Completed from: " + firstFile);
        System.out.println("Completed to  : " + lastFile);
        System.out.println("----------------------------------------");

        return end;
    }

    private static File[] getSortedFiles(File folder) {
        if (!folder.exists()) return null;

        File[] files = folder.listFiles((d, n) -> n.endsWith(".txt"));
        if (files == null) return null;

        Arrays.sort(files, (f1, f2) -> {
            int[] p1 = extract(f1.getName());
            int[] p2 = extract(f2.getName());

            if (p1[0] != p2[0]) return Integer.compare(p1[0], p2[0]);
            return Integer.compare(p1[1], p2[1]);
        });

        return files;
    }

    private static int[] extract(String name) {
        String[] parts = name.replace(".txt", "").split("_");
        return new int[]{
                Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2])
        };
    }
}