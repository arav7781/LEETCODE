import java.util.*;

class Solution {
    private static final long MOD = 1_000_000_007L;
    public int maximumXorProduct(long a, long b, int n) {
        long lowMask = n == 0 ? 0L : ((1L << n) - 1L);
        long aLow = a & lowMask;
        long bLow = b & lowMask;
        long aHigh = a & ~lowMask;
        long bHigh = b & ~lowMask;
        long diffMask = (aLow ^ bLow) & lowMask; // bits where a and b differ
        long equalMask = (~(aLow ^ bLow)) & lowMask; // bits where a and b are equal
        long commonWeight = equalMask; // after optimal choice both numbers have 1 on these bits
        long D = diffMask; // total sum of exclusive weights
        long target = D >>> 1; // floor(D/2)
        long y = 0L;
        for (int i = 60; i >= 0; i--) {
            long w = 1L << i;
            if ((diffMask & w) != 0) {
                if (y + w <= target) {
                    y += w;
                }
            }
        }
        long bestY = y;
        long bestDiff = Math.abs(2L * y - D);
        long unused = diffMask & ~bestY;
        if (unused != 0) {
            long smallest = Long.lowestOneBit(unused);
            long y2 = bestY + smallest;
            long diff2 = Math.abs(2L * y2 - D);
            if (diff2 < bestDiff) {
                bestY = y2;
            }
        }
        long A_low = commonWeight + bestY;
        long B_low = commonWeight + (D - bestY);
        long finalA = aHigh + A_low;
        long finalB = bHigh + B_low;
        long result = ((finalA % MOD) * (finalB % MOD)) % MOD;
        return (int) result;
    }
}
