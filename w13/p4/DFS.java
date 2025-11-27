package w13.p4;

import java.util.*;

public class DFS {
    public void DFS(List<List<Integer>> adjList, int start) {
        int n = adjList.size();
        boolean[] vis = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (!vis[u]) {
                vis[u] = true;
                System.out.print(u + " ");
                List<Integer> adjU = adjList.get(u);
                for (int i = adjU.size() - 1; i >= 0; i--) {
                    if (!vis[adjU.get(i)])
                        stack.push(adjU.get(i));
                }
            }
        }
    }
}