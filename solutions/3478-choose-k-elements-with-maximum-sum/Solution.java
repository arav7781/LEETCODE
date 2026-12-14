import java.util.*;

class Solution {
    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Integer.compare(nums1[a], nums1[b]));
        long[] ans = new long[n];
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // keep top k values
        long sumTop = 0L;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && nums1[idx[j]] == nums1[idx[i]]) {
                j++;
            }
            // compute answers for current group (no equal values counted)
            for (int p = i; p < j; p++) {
                ans[idx[p]] = sumTop;
            }
            // add current group's nums2 values to the structure
            for (int p = i; p < j; p++) {
                int val = nums2[idx[p]];
                minHeap.offer(val);
                sumTop += val;
                if (minHeap.size() > k) {
                    sumTop -= minHeap.poll();
                }
            }
            i = j;
        }
        return ans;
    }
}
