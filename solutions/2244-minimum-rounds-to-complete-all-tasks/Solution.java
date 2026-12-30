public class Solution {
    public int minimumRounds(int[] tasks) {
        java.util.Map<Integer, Integer> freq = new java.util.HashMap<>();
        for (int t : tasks) {
            freq.put(t, freq.getOrDefault(t, 0) + 1);
        }
        int total = 0;
        for (int cnt : freq.values()) {
            if (cnt == 1) return -1;
            total += cnt / 3 + (cnt % 3 == 0 ? 0 : 1);
        }
        return total;
    }
}
