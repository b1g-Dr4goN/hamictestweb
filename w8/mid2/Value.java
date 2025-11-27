package w8.mid2;

import java.util.HashMap;
import java.util.Map;

public class Value {
    public long getMinValue(int[] v) {
        Map<Integer, Integer> mp = new HashMap<>();
        long sum = 0;
        for (int i = 0; i < v.length; i++) {
            mp.put(v[i], mp.getOrDefault(v[i], 0) + 1);
            sum += v[i];    
        }
        long minValue = sum - v[0] * mp.get(v[0]);
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            long tmp = sum - entry.getKey().intValue() * entry.getValue().intValue();
            if (minValue > tmp)
                minValue = tmp;
        }
        return minValue;
    }    
}
