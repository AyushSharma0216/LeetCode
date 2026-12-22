class Solution {
    public int majorityElement(int[] nums) {
        int majority = 0;
        int max=0;
        for(int i=0; i<nums.length; i++){
            if(majority==0){
                max = nums[i];
                
            }
            if(nums[i]==max){
                majority++;
            }
            else{
                majority--;
            }
        }
        return max;
    }
}