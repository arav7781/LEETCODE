import java.util.*;
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private int maxLen = 0;
    public int longestZigZag(TreeNode root) {
        dfs(root);
        return maxLen;
    }
    private int[] dfs(TreeNode node) {
        if (node == null) {
            // return -1 so that adding 1 yields 0 for leaf edges
            return new int[]{-1, -1};
        }
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);
        int leftZig = 1 + left[1];   // move left then expect right
        int rightZig = 1 + right[0]; // move right then expect left
        maxLen = Math.max(maxLen, Math.max(leftZig, rightZig));
        return new int[]{leftZig, rightZig};
    }
}
