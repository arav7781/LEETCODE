import java.util.*;

class Solution {
    public int findTheLongestSubstring(String s) {
        int n = s.length();
        int mask = 0; // bits for a,e,i,o,u
        int[] first = new int[1 << 5];
        Arrays.fill(first, -1);
        first[0] = 0; // empty prefix
        int max = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            switch (c) {
                case 'a': mask ^= 1 << 0; break;
                case 'e': mask ^= 1 << 1; break;
                case 'i': mask ^= 1 << 2; break;
                case 'o': mask ^= 1 << 3; break;
                case 'u': mask ^= 1 << 4; break;
                default: break;
            }
            if (first[mask] != -1) {
                max = Math.max(max, i + 1 - first[mask]);
            } else {
                first[mask] = i + 1;
            }
        }
        return max;
    }
}
