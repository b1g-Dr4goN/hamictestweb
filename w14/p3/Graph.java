package w14.p3;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class Graph {
    public class Pair implements Comparable<Pair> {
        int weight;
        int vertex;

        public Pair(int weight, int vertex) {
            this.weight = weight;
            this.vertex = vertex;
        }

        @Override
        public int compareTo(Pair other) {
            return this.weight - other.weight;
        }
    }
    
    public int[] djikstra(int[][] a, int x, int y) {
        int V = a.length;
        int[] dist = new int[V];
        int[] trace = new int[V];
        boolean[] visited = new boolean[V];
        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            visited[i] = false;
            trace[i] = -1;
        }
        dist[x] = 0;
        Queue<Pair> pq = new PriorityQueue<>();
        pq.offer(new Pair(0, x));
        while (!pq.isEmpty()) {
            Pair u = pq.poll();
            if (visited[u.vertex])
                continue;
            visited[u.vertex] = true;
            if (u.vertex == y)
                break;
            for (int v = 0; v < V; v++) {
                if (a[u.vertex][v] > 0 && !visited[v] && dist[u.vertex] + a[u.vertex][v] < dist[v]) {
                    dist[v] = dist[u.vertex] + a[u.vertex][v];
                    trace[v] = u.vertex;
                    pq.offer(new Pair(dist[v], v));
                }
            }
        }
        if (dist[y] == Integer.MAX_VALUE)
            return new int[0];
        
        
        List<Integer> path = new ArrayList<>();
        for (int v = y; v != -1; v = trace[v]) {
            path.add(v);
        }

        int[] ans = new int[path.size()];
        for (int i = 0; i < path.size(); i++) {
            ans[i] = path.get(path.size() - 1 - i);
        }

        return ans;
    }
}