class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;

        // step 1: from the right, find the first digit smaller than the next one
        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;

        // step 2: swap it with the first bigger digit from the right
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }

        // step 3: reverse everything after i
        reverse(nums, i + 1, n - 1);
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private void reverse(int[] a, int l, int r) {
        while (l < r) {
            swap(a, l, r);
            l++;
            r--;
        }
    }
}