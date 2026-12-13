import java.util.*;

class Solution {
    public int maximumLength(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int v : nums) {
            freq.put(v, freq.getOrDefault(v, 0) + 1);
        }
        int ans = 1;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int x = entry.getKey();
            int cnt = entry.getValue();
            if (x == 1) {
                int len = (cnt % 2 == 1) ? cnt : (cnt > 0 ? cnt - 1 : 0);
                if (len > ans) ans = len;
                continue;
            }
            if (cnt < 2) continue; // need at least two copies of the base for length > 1
            int cur = x;
            int step = 0;
            while (true) {
                if (step == 0) {
                    if (freq.getOrDefault(cur, 0) < 2) break;
                } else {
                    int ccur = freq.getOrDefault(cur, 0);
                    if (ccur >= 1) {
                        int len = 2 * step + 1;
                        if (len > ans) ans = len;
                    }
                    if (ccur < 2) break;
                }
                long next = (long) cur * (long) cur;
                if (next > 1_000_000_000L) break;
                cur = (int) next;
                step++;
            }
        }
        return ans;
    }
}
