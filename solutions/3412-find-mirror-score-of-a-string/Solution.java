import java.util.*;

class Solution {
    public long calculateScore(String s) {
        int n = s.length();
        @SuppressWarnings("unchecked")
        TreeSet<Integer>[] sets = new TreeSet[26];
        for (int i = 0; i < 26; i++) {
            sets[i] = new TreeSet<>();
        }
        long score = 0L;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            char mirror = (char) ('z' - (c - 'a'));
            int mirrorIdx = mirror - 'a';
            TreeSet<Integer> mirrorSet = sets[mirrorIdx];
            Integer j = mirrorSet.floor(i - 1);
            if (j != null) {
                score += (long) i - j;
                mirrorSet.remove(j);
                // i is marked, do not add to its own set
            } else {
                sets[c - 'a'].add(i);
            }
        }
        return score;
    }
}
