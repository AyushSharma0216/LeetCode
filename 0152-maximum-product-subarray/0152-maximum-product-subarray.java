class Solution {
    public int maxProduct(int[] nums) {
        int ans = nums[0];
        int max = nums[0];
        int min = nums[0];
        for(int i=1; i<nums.length; i++){
            int p1 = max*nums[i];
            int p2 = min*nums[i];

            max = Math.max(nums[i], Math.max(p1, p2));
            min = Math.min(nums[i], Math.min(p1, p2));

            ans = Math.max(ans, max);
        }
        return ans;
    }
}