import java.util.*;

class Solution {
    public long maximumTotalSum(int[] maximumHeight) {
        if (maximumHeight == null || maximumHeight.length == 0) return -1L;
        int n = maximumHeight.length;
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) arr[i] = maximumHeight[i];
        Arrays.sort(arr, Collections.reverseOrder());
        long next = Long.MAX_VALUE;
        long total = 0L;
        for (int val : arr) {
            long allowed = Math.min((long) val, next - 1);
            if (allowed <= 0) return -1L;
            total += allowed;
            next = allowed;
        }
        return total;
    }
}
