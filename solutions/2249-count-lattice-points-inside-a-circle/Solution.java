import java.util.*;

public class Solution {
    public int countLatticePoints(int[][] circles) {
        int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE, maxY = Integer.MIN_VALUE;
        for (int[] c : circles) {
            int x = c[0], y = c[1], r = c[2];
            minX = Math.min(minX, x - r);
            maxX = Math.max(maxX, x + r);
            minY = Math.min(minY, y - r);
            maxY = Math.max(maxY, y + r);
        }
        int count = 0;
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int[] c : circles) {
                    int dx = x - c[0];
                    int dy = y - c[1];
                    int r = c[2];
                    if ((long)dx * dx + (long)dy * dy <= (long)r * r) {
                        count++;
                        break;
                    }
                }
            }
        }
        return count;
    }
}
