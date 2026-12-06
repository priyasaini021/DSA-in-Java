 import java.util.*;

public class KosarajuAlgorithm {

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
        }
    }

    public static void dfs1(
        Graph graph, int curr,
        boolean[] vis, Stack<Integer> stack) {

        vis[curr] = true;

        for (int neigh : graph.adj[curr]) {
            if (!vis[neigh]) {
                dfs1(graph, neigh, vis, stack);
            }
        }

        stack.push(curr);
    }

    public static void dfs2(
        Graph graph, int curr, boolean[] vis) {

        vis[curr] = true;

        System.out.print(curr + " ");

        for (int neigh : graph.adj[curr]) {
            if (!vis[neigh]) {
                dfs2(graph, neigh, vis);
            }
        }
    }

    public static void kosaraju(Graph graph) {

        int V = graph.V;

        // Step 1: DFS and store finishing order
        boolean[] vis = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs1(graph, i, vis, stack);
            }
        }

        // Step 2: Reverse the graph
        Graph transpose = new Graph(V);

        for (int i = 0; i < V; i++) {
            for (int neigh : graph.adj[i]) {
                transpose.addEdge(neigh, i);
            }
        }

        // Step 3: DFS on reversed graph
        Arrays.fill(vis, false);

        int count = 0;

        System.out.println("Strongly Connected Components:");

        while (!stack.isEmpty()) {

            int curr = stack.pop();

            if (!vis[curr]) {

                count++;

                System.out.print("SCC " + count + ": ");

                dfs2(transpose, curr, vis);

                System.out.println();
            }
        }
    }

    public static void main(String[] args) {

        Graph graph = new Graph(5);

        graph.addEdge(0, 2);
        graph.addEdge(0, 3);
        graph.addEdge(1, 0);
        graph.addEdge(2, 1);
        graph.addEdge(3, 4);

        kosaraju(graph);
    }
}
