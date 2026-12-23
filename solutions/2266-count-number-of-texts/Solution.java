import java.util.*;

public class Solution {
    private static final int MOD = 1_000_000_007;
    public int countTexts(String pressedKeys) {
        int n = pressedKeys.length();
        long[] dp3 = new long[n + 1];
        long[] dp4 = new long[n + 1];
        dp3[0] = 1;
        dp4[0] = 1;
        for (int i = 1; i <= n; i++) {
            long sum3 = 0;
            for (int k = 1; k <= 3; k++) {
                if (i - k >= 0) {
                    sum3 += dp3[i - k];
                }
            }
            dp3[i] = sum3 % MOD;
            long sum4 = 0;
            for (int k = 1; k <= 4; k++) {
                if (i - k >= 0) {
                    sum4 += dp4[i - k];
                }
            }
            dp4[i] = sum4 % MOD;
        }
        long result = 1;
        int i = 0;
        while (i < n) {
            char c = pressedKeys.charAt(i);
            int j = i;
            while (j < n && pressedKeys.charAt(j) == c) {
                j++;
            }
            int len = j - i;
            if (c == '7' || c == '9') {
                result = result * dp4[len] % MOD;
            } else {
                result = result * dp3[len] % MOD;
            }
            i = j;
        }
        return (int) result;
    }
}
