public class Solution {
    public int minOperations(int[] nums) {
        long totalIncrements = 0;
        int maxBits = 0;
        for (int num : nums) {
            totalIncrements += Integer.bitCount(num);
            if (num > 0) {
                int bits = 32 - Integer.numberOfLeadingZeros(num);
                if (bits > maxBits) maxBits = bits;
            }
        }
        return (int)(totalIncrements + Math.max(0, maxBits - 1));
    }
}
