package w14.p1;

import java.util.*;

class Kruskal {
    int V;
    List<Edge> edges;

    Kruskal(int vertices, List<List<Graph.Pair>> adjList) {
        Graph g = new Graph(vertices);
        g.adjList = adjList;
        edges = g.getAllEdges();
        V = vertices;
    }

    class DSU {
        int[] parent, rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++)
                parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x)
                parent[x] = find(parent[x]);
            return parent[x];
        }

        boolean union(int x, int y) {
            int rx = find(x), ry = find(y);
            if (rx == ry)
                return false;
            if (rank[rx] < rank[ry])
                parent[rx] = ry;
            else if (rank[rx] > rank[ry])
                parent[ry] = rx;
            else {
                parent[ry] = rx;
                rank[rx]++;
            }
            return true;
        }
    }

    public void kruskalMST() {
        edges.sort((o1, o2) -> o1.compareTo(o2));
        DSU dsu = new DSU(V);
        List<Edge> T = new ArrayList<>();

        for (Edge e : edges) {
            if (dsu.union(e.src, e.dest)) {
                T.add(e);
            }
        }

        System.out.println("Các cạnh trong Minimum Spanning Tree:");
        for (Edge e : T)
            System.out.println(e);
    }
}