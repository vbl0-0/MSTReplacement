import java.util.*;

public class KruskalMST {
    private int[] parent;

    private int find(int i) {
        if (parent[i] == i) return i;
        return parent[i] = find(parent[i]);
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    public List<Edge> buildMST(Graph graph) {
        Collections.sort(graph.edges);
        parent = new int[graph.vertices + 1];
        for (int i = 1; i <= graph.vertices; i++) parent[i] = i;

        List<Edge> mst = new ArrayList<>();
        for (Edge e : graph.edges) {
            if (find(e.src) != find(e.dest)) {
                mst.add(e);
                union(e.src, e.dest);
            }
        }
        return mst;
    }

    public void showComponents(List<Edge> mst, int vertices) {
        parent = new int[vertices + 1];
        for (int i = 1; i <= vertices; i++) parent[i] = i;
        for (Edge e : mst) union(e.src, e.dest);

        Map<Integer, List<Integer>> comps = new HashMap<>();
        for (int i = 1; i <= vertices; i++) {
            int root = find(i);
            comps.putIfAbsent(root, new ArrayList<>());
            comps.get(root).add(i);
        }
        System.out.println("Components: " + comps.values());
    }

    public Edge findReplacementEdge(Graph graph, List<Edge> mst, int vertices) {
        parent = new int[vertices + 1];
        for (int i = 1; i <= vertices; i++) parent[i] = i;
        for (Edge e : mst) union(e.src, e.dest);

        Edge replacement = null;
        for (Edge e : graph.edges) {
            int a = find(e.src);
            int b = find(e.dest);
            if (a != b) {
                if (replacement == null || e.weight < replacement.weight) {
                    replacement = e;
                }
            }
        }
        return replacement;
    }
}
