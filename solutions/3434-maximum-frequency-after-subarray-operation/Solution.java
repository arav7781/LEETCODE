import java.util.*;

class Solution {
    public int maxFrequency(int[] nums, int k) {
        int n = nums.length;
        int countK = 0;
        for (int num : nums) {
            if (num == k) countK++;
        }
        int answer = countK; // at least original frequency
        int i = 0;
        while (i < n) {
            int val = nums[i];
            int j = i;
            while (j < n && nums[j] == val) {
                j++;
            }
            int len = j - i;
            if (val != k) {
                answer = Math.max(answer, countK + len);
            } else {
                // val == k, already counted in countK
                answer = Math.max(answer, countK);
            }
            i = j;
        }
        return answer;
    }
}
