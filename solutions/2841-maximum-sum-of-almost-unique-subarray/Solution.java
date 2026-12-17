import java.util.*;

public class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {
        int n = nums.size();
        if (n < k) return 0L;
        Map<Integer, Integer> freq = new HashMap<>();
        long sum = 0;
        int distinct = 0;
        for (int i = 0; i < k; i++) {
            int val = nums.get(i);
            sum += val;
            int cnt = freq.getOrDefault(val, 0);
            if (cnt == 0) distinct++;
            freq.put(val, cnt + 1);
        }
        long max = (distinct >= m) ? sum : 0L;
        for (int i = k; i < n; i++) {
            int add = nums.get(i);
            sum += add;
            int cntAdd = freq.getOrDefault(add, 0);
            if (cntAdd == 0) distinct++;
            freq.put(add, cntAdd + 1);
            int remove = nums.get(i - k);
            sum -= remove;
            int cntRem = freq.get(remove);
            if (cntRem == 1) {
                freq.remove(remove);
                distinct--;
            } else {
                freq.put(remove, cntRem - 1);
            }
            if (distinct >= m && sum > max) {
                max = sum;
            }
        }
        return max;
    }
}
