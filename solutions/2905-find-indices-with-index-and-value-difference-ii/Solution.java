import java.util.*;

class Solution {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int n = nums.length;
        int D = indexDifference;
        int V = valueDifference;
        // Prefix max/min values and their indices
        int[] leftMaxVal = new int[n];
        int[] leftMaxIdx = new int[n];
        int[] leftMinVal = new int[n];
        int[] leftMinIdx = new int[n];
        leftMaxVal[0] = nums[0];
        leftMaxIdx[0] = 0;
        leftMinVal[0] = nums[0];
        leftMinIdx[0] = 0;
        for (int i = 1; i < n; i++) {
            if (nums[i] > leftMaxVal[i - 1]) {
                leftMaxVal[i] = nums[i];
                leftMaxIdx[i] = i;
            } else {
                leftMaxVal[i] = leftMaxVal[i - 1];
                leftMaxIdx[i] = leftMaxIdx[i - 1];
            }
            if (nums[i] < leftMinVal[i - 1]) {
                leftMinVal[i] = nums[i];
                leftMinIdx[i] = i;
            } else {
                leftMinVal[i] = leftMinVal[i - 1];
                leftMinIdx[i] = leftMinIdx[i - 1];
            }
        }
        // Suffix max/min values and their indices
        int[] rightMaxVal = new int[n];
        int[] rightMaxIdx = new int[n];
        int[] rightMinVal = new int[n];
        int[] rightMinIdx = new int[n];
        rightMaxVal[n - 1] = nums[n - 1];
        rightMaxIdx[n - 1] = n - 1;
        rightMinVal[n - 1] = nums[n - 1];
        rightMinIdx[n - 1] = n - 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > rightMaxVal[i + 1]) {
                rightMaxVal[i] = nums[i];
                rightMaxIdx[i] = i;
            } else {
                rightMaxVal[i] = rightMaxVal[i + 1];
                rightMaxIdx[i] = rightMaxIdx[i + 1];
            }
            if (nums[i] < rightMinVal[i + 1]) {
                rightMinVal[i] = nums[i];
                rightMinIdx[i] = i;
            } else {
                rightMinVal[i] = rightMinVal[i + 1];
                rightMinIdx[i] = rightMinIdx[i + 1];
            }
        }
        // Check each position
        for (int i = 0; i < n; i++) {
            if (i - D >= 0) {
                int jMax = leftMaxIdx[i - D];
                if (Math.abs((long)nums[i] - (long)leftMaxVal[i - D]) >= V) {
                    return new int[]{i, jMax};
                }
                int jMin = leftMinIdx[i - D];
                if (Math.abs((long)nums[i] - (long)leftMinVal[i - D]) >= V) {
                    return new int[]{i, jMin};
                }
            }
            if (i + D < n) {
                int jMax = rightMaxIdx[i + D];
                if (Math.abs((long)nums[i] - (long)rightMaxVal[i + D]) >= V) {
                    return new int[]{i, jMax};
                }
                int jMin = rightMinIdx[i + D];
                if (Math.abs((long)nums[i] - (long)rightMinVal[i + D]) >= V) {
                    return new int[]{i, jMin};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
