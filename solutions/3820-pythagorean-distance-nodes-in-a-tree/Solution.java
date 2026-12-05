import java.util.*;

public class Solution {
    public int specialNodes(int n, int[][] edges, int x, int y, int z) {
        List<Integer>[] g = new ArrayList[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        int[] dx = bfs(x, g, n);
        int[] dy = bfs(y, g, n);
        int[] dz = bfs(z, g, n);
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            int a = dx[i], b = dy[i], c = dz[i];
            if (a > b) {int t = a; a = b; b = t;}
            if (b > c) {int t = b; b = c; c = t;}
            if (a > b) {int t = a; a = b; b = t;}
            long left = (long)a * a + (long)b * b;
            long right = (long)c * c;
            if (left == right) cnt++;
        }
        return cnt;
    }
    private int[] bfs(int start, List<Integer>[] g, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        dist[start] = 0;
        q.add(start);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : g[u]) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }
        return dist;
    }
}
