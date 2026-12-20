import java.util.*;

public class Solution {
    public long countPairs(int n, int[][] edges) {
        DSU dsu = new DSU(n);
        for (int[] e : edges) {
            dsu.union(e[0], e[1]);
        }
        long[] componentSize = new long[n];
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            componentSize[root]++;
        }
        long totalPairs = (long) n * (n - 1) / 2;
        long reachable = 0;
        for (long sz : componentSize) {
            if (sz > 1) {
                reachable += sz * (sz - 1) / 2;
            }
        }
        return totalPairs - reachable;
    }

    private static class DSU {
        int[] parent;
        int[] size;
        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) return;
            if (size[ra] < size[rb]) {
                int tmp = ra; ra = rb; rb = tmp;
            }
            parent[rb] = ra;
            size[ra] += size[rb];
        }
    }
}
