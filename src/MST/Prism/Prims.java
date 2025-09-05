package MST.Prism;

import java.util.*;

public class Prims {

    private static final int INF = Integer.MAX_VALUE;

    public static void primMST(int[][] graph, int v) {
        int[] parent = new int[v];
        int[] key = new int[v];
        boolean[] mstset = new boolean[v];

        Arrays.fill(key, INF);

        key[0] = 0;
        parent[0] = -1;

        for (int count = 0; count < v - 1; count++) {
            int u = minKey(key, mstset, v);
            mstset[u] = true;

            for (int i = 0; i < v; i++) {
                if (graph[u][i] != 0 && !mstset[i] && graph[u][i] < key[i]) {
                    parent[i] = u;
                    key[i] = graph[u][i];
                }
            }
        }
        printMST(parent, graph, v);
    }

    private static int minKey(int[] key, boolean[] mstSet, int V) {
        int min = INF, min_index = -1;

        for (int v = 0; v < V; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                min_index = v;
            }
        }
        return min_index;
    }

    private static void printMST(int[] parent, int[][] graph, int v) {
        System.out.println("Edges \t Weight");

        for (int i = 1; i < v; i++) {
            System.out.println(parent[i] + " - " + i + "\t" + graph[i][parent[i]]);
        }
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 2, 0, 0, 0, 6, 0},
            {2, 0, 6, 0, 0, 0, 14},
            {0, 6, 0, 12, 0, 0, 0},
            {0, 0, 12, 0, 20, 0, 28},
            {0, 0, 0, 20, 0, 30, 35},
            {6, 0, 0, 0, 30, 0, 0},
            {0, 14, 0, 28, 35, 0, 0}
        };

        primMST(graph, graph.length);
    }
}
