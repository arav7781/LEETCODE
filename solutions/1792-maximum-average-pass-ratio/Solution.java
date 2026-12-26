import java.util.*;

class Solution {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Double.compare(delta(b[0], b[1]), delta(a[0], a[1])));
        for (int[] c : classes) {
            pq.offer(c);
        }
        for (int i = 0; i < extraStudents; i++) {
            int[] cur = pq.poll();
            cur[0]++;
            cur[1]++;
            pq.offer(cur);
        }
        double sum = 0.0;
        for (int[] c : classes) {
            sum += (double) c[0] / c[1];
        }
        return sum / classes.length;
    }
    private double delta(int pass, int total) {
        return ((double) (pass + 1) / (total + 1)) - ((double) pass / total);
    }
}
