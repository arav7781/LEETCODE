import java.util.*;

public class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return build(nums, 0, nums.length);
    }
    private TreeNode build(int[] nums, int left, int right) {
        if (left >= right) return null;
        int maxIdx = left;
        for (int i = left + 1; i < right; i++) {
            if (nums[i] > nums[maxIdx]) maxIdx = i;
        }
        TreeNode node = new TreeNode(nums[maxIdx]);
        node.left = build(nums, left, maxIdx);
        node.right = build(nums, maxIdx + 1, right);
        return node;
    }
}
