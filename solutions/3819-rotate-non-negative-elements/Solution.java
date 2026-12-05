import java.util.*;

public class Solution {
    public int[] rotateElements(int[] nums, int k) {
        int n = nums.length;
        List<Integer> pos = new ArrayList<>();
        for (int num : nums) {
            if (num >= 0) pos.add(num);
        }
        int m = pos.size();
        if (m == 0) return nums;
        int rot = k % m;
        if (rot != 0) {
            List<Integer> rotated = new ArrayList<>(m);
            for (int i = rot; i < m; i++) rotated.add(pos.get(i));
            for (int i = 0; i < rot; i++) rotated.add(pos.get(i));
            pos = rotated;
        }
        int idx = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] >= 0) {
                nums[i] = pos.get(idx++);
            }
        }
        return nums;
    }
}
