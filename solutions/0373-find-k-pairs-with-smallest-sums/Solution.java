import java.util.*;

public class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0 || k <= 0) {
            return result;
        }
        int n1 = nums1.length;
        int n2 = nums2.length;
        class Node {
            int i, j;
            long sum;
            Node(int i, int j, long sum) { this.i = i; this.j = j; this.sum = sum; }
        }
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a.sum));
        int limit = Math.min(k, n1);
        for (int i = 0; i < limit; i++) {
            pq.offer(new Node(i, 0, (long) nums1[i] + nums2[0]));
        }
        while (k > 0 && !pq.isEmpty()) {
            Node cur = pq.poll();
            List<Integer> pair = new ArrayList<>(2);
            pair.add(nums1[cur.i]);
            pair.add(nums2[cur.j]);
            result.add(pair);
            k--;
            if (cur.j + 1 < n2) {
                pq.offer(new Node(cur.i, cur.j + 1, (long) nums1[cur.i] + nums2[cur.j + 1]));
            }
        }
        return result;
    }
}
