import java.util.*;

class Solution {
    public int numberOfPairs(int[][] points) {
        int n = points.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int xi = points[i][0];
            int yi = points[i][1];
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                int xj = points[j][0];
                int yj = points[j][1];
                // A is upper left of B: xi < xj and yi > yj
                if (xi < xj && yi > yj) {
                    boolean ok = true;
                    int minX = xi, maxX = xj;
                    int minY = yj, maxY = yi;
                    for (int k = 0; k < n; k++) {
                        if (k == i || k == j) continue;
                        int xk = points[k][0];
                        int yk = points[k][1];
                        if (xk >= minX && xk <= maxX && yk >= minY && yk <= maxY) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) count++;
                }
            }
        }
        return count;
    }
}
