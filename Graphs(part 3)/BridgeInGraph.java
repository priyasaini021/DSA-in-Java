import java.util.*;

public class BridgeInGraph {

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
        boolean[] vis, int[] disc, int[] low) {

        vis[curr] = true;

        disc[curr] = low[curr] = ++time;

        for (int neigh : graph.adj[curr]) {

            if (neigh == par) {
                continue;
            }

            if (vis[neigh]) {

                low[curr] = Math.min(
                    low[curr], disc[neigh]
                );

            } else {

                dfs(graph, neigh, curr, vis, disc, low);

                low[curr] = Math.min(
                    low[curr], low[neigh]
                );

                // Bridge condition
                if (low[neigh] > disc[curr]) {

                    System.out.println(
                        curr + " - " + neigh
                    );
                }
            }
        }
    }

    public static void getBridges(Graph graph) {

        int V = graph.V;

        boolean[] vis = new boolean[V];
        int[] disc = new int[V];
        int[] low = new int[V];

        time = 0;

        System.out.println("Bridges in Graph:");

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs(graph, i, -1, vis, disc, low);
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

        getBridges(graph);
    }
}

