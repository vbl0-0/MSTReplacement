import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph(4);
        graph.addEdge(1, 2, 1);
        graph.addEdge(2, 3, 2);
        graph.addEdge(3, 4, 3);
        graph.addEdge(4, 1, 4);

        KruskalMST kruskal = new KruskalMST();
        List<Edge> mst = kruskal.buildMST(graph);

        System.out.println("Initial MST edges:");
        mst.forEach(System.out::println);

        // Remove one edge
        Edge removed = mst.remove(1);
        System.out.println("\nRemoved edge: " + removed);

        // Show components
        kruskal.showComponents(mst, graph.vertices);

        // Find replacement
        Edge replacement = kruskal.findReplacementEdge(graph, mst, graph.vertices);
        System.out.println("\nReplacement edge found: " + replacement);

        mst.add(replacement);
        System.out.println("\nNew MST:");
        mst.forEach(System.out::println);
    }
}
