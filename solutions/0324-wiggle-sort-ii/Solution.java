import java.util.*;

class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        if (n <= 1) return;
        int[] copy = nums.clone();
        Arrays.sort(copy);
        int median = copy[(n - 1) / 2];
        int left = 0, i = 0, right = n - 1;
        while (i <= right) {
            int mappedI = (1 + 2 * i) % (n | 1);
            if (nums[mappedI] > median) {
                int mappedLeft = (1 + 2 * left) % (n | 1);
                swap(nums, mappedI, mappedLeft);
                left++; i++;
            } else if (nums[mappedI] < median) {
                int mappedRight = (1 + 2 * right) % (n | 1);
                swap(nums, mappedI, mappedRight);
                right--;
            } else {
                i++;
            }
        }
    }
    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
