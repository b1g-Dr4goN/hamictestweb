package w5.rotatequeue;

import java.util.LinkedList;
import java.util.Queue;

public class RotateQueue {
    public Queue rotate(int a[], int n, int k) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) 
            q.add(a[i]);
        for (int i = 0; i < k; i++)
            q.add(q.poll());
        return q;
    }
}
