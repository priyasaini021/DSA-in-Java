
    import java.util.*;

public class ArticulationPoint {

    static class Graph {

        int V;
        ArrayList<Integer>[] adj;

        @SuppressWarnings("unchecked")
        Graph(int V) {
            this.V = V;
            adj = new ArrayList[V];

            for (int i = 0; i < V; i++) {
                adj[i] = new ArrayList<>();
            }
        }

        void addEdge(int u, int v) {
            adj[u].add(v);
            adj[v].add(u);
        }
    }

    static int time = 0;

    public static void dfs(
        Graph graph, int curr, int par,
        boolean[] vis, int[] disc,
        int[] low, boolean[] ap) {

        vis[curr] = true;

        disc[curr] = low[curr] = ++time;

        int children = 0;

        for (int neigh : graph.adj[curr]) {

            if (neigh == par) {
                continue;
            }

            if (vis[neigh]) {

                low[curr] = Math.min(
                    low[curr], disc[neigh]
                );

            } else {

                dfs(graph, neigh, curr, vis, disc, low, ap);

                low[curr] = Math.min(
                    low[curr], low[neigh]
                );

                // Non-root articulation condition
                if (par != -1 &&
                    low[neigh] >= disc[curr]) {

                    ap[curr] = true;
                }

                children++;
            }
        }

        // Root articulation condition
        if (par == -1 && children > 1) {
            ap[curr] = true;
        }
    }

    public static void getArticulationPoints(Graph graph) {

        int V = graph.V;

        boolean[] vis = new boolean[V];
        int[] disc = new int[V];
        int[] low = new int[V];
        boolean[] ap = new boolean[V];

        time = 0;

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs(graph, i, -1, vis, disc, low, ap);
            }
        }

        System.out.println("Articulation Points:");

        for (int i = 0; i < V; i++) {
            if (ap[i]) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {

        Graph graph = new Graph(5);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 3);
        graph.addEdge(1, 2);
        graph.addEdge(3, 4);

        getArticulationPoints(graph);
    }
}

