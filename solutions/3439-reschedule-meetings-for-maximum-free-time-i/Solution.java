import java.util.*;

class Solution {
    public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
        int n = startTime.length;
        long[] gaps = new long[n + 1];
        // gap before first meeting
        gaps[0] = startTime[0];
        // gaps between meetings
        for (int i = 1; i < n; i++) {
            gaps[i] = (long) startTime[i] - endTime[i - 1];
        }
        // gap after last meeting
        gaps[n] = (long) eventTime - endTime[n - 1];

        int maxWindow = Math.min(k + 1, n + 1);
        long sum = 0;
        for (int i = 0; i < maxWindow; i++) {
            sum += gaps[i];
        }
        long best = sum;
        for (int i = maxWindow; i < gaps.length; i++) {
            sum += gaps[i] - gaps[i - maxWindow];
            if (sum > best) best = sum;
        }
        return (int) best;
    }
}
