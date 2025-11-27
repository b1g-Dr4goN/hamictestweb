package w5.recentcounter;

import java.util.Queue;
import java.util.LinkedList;

public class RecentCounter {
    Queue<Integer> q = new LinkedList<>();
    public RecentCounter() {
        
    }
    
    public int ping(int t) {
        q.add(t);
        while (true) {
            int val = q.peek();
            if (val >= t - 3000)
                break;
            q.remove();
        }
        return q.size();
    }
}
