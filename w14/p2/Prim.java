package w14.p2;

public class Prim {
    private int numVertices;
    private int[][] graph;

    /**
     * Khởi tạo đối tượng với ma trận kề của đồ thị.
     *
     * @param graph Ma trận kề thể hiện trọng số các cạnh. 9999 biểu thị không có
     *              cạnh.
     */
    public Prim(int[][] graph) {
        this.numVertices = graph.length;
        this.graph = graph;
    }

    /**
     * Thực hiện thuật toán Prim để tìm MST.
     *
     * @return mảng parent, trong đó parent[i] là đỉnh cha của đỉnh i trong MST.
     */
    private int minKey(int[] key, boolean[] mstSet) {
        int min = Integer.MAX_VALUE, minIdx = -1;
        for (int v = 0; v < numVertices; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                minIdx = v;
            }
        }
        return minIdx;
    }

    public int[] primMST() {
        int[] parent = new int[numVertices];
        int[] key = new int[numVertices];
        boolean[] mstSet = new boolean[numVertices];
        for (int i = 0; i < numVertices - 1; i++) {
            int u = minKey(key, mstSet);
            mstSet[u] = true;
            for (int v = 0; v < numVertices; v++) {
                if (graph[u][v] != 0 && graph[u][v] != Integer.MAX_VALUE && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }
        return parent;
    }

}
