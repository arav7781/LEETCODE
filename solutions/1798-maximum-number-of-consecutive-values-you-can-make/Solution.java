import java.util.*;

public class Solution {
    public int getMaximumConsecutive(int[] coins) {
        Arrays.sort(coins);
        long cur = 0;
        for (int v : coins) {
            if (v <= cur + 1) {
                cur += v;
            } else {
                break;
            }
        }
        return (int)(cur + 1);
    }
}
