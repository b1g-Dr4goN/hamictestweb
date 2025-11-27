package w13.p3;

import java.io.*;
import java.util.*;
@SuppressWarnings({"unchecked", "deprecation"})
public class BFS
{
	public static List<List<Integer>> readGraphFromFile(String fileName) {
	    try {
            Scanner sc = new Scanner(new FileReader(fileName));
            int n = Integer.parseInt(sc.nextLine());
            if (n == 0) {
                sc.close();
                return null;
            }
            List<List<Integer>> adj = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                List<Integer> adjI = new ArrayList<>();
                String[] inp = sc.nextLine().split(" ");
                for (int j = 1; j < inp.length; j++) {
                    adjI.add(Integer.parseInt(inp[j]));
                }
                adj.add(adjI);
            }
            sc.close();
            return adj;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
	
	public void bfs(List<List<Integer>> adjList, int start) {
        int n = adjList.size();
        boolean[] vis = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        vis[start] = true;
        queue.offer(start);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            System.out.print(u + " ");
            for (int v : adjList.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    queue.offer(v);
                }
            }
        }
    }
}