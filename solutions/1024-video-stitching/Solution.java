import java.util.*;

class Solution {
    public int videoStitching(int[][] clips, int time) {
        if (time == 0) return 0;
        Arrays.sort(clips, (a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(b[1], a[1]);
        });
        int ans = 0;
        int end = 0;
        int farthest = 0;
        int i = 0;
        int n = clips.length;
        while (end < time) {
            while (i < n && clips[i][0] <= end) {
                farthest = Math.max(farthest, clips[i][1]);
                i++;
            }
            if (farthest == end) {
                return -1;
            }
            ans++;
            end = farthest;
        }
        return ans;
    }
}
