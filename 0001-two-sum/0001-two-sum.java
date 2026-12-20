class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int need = target-nums[i];
            if(map.containsKey(need)){
                return new int[]{map.get(need), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}






        
        // int a, b;
        // int sum=0;
        // for(int i=0;i<nums.length-1;i++){
        //     for(int j=i+1; j<nums.length; j++){
        //         sum=nums[i]+nums[j];
        //         if(sum==target){
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return new int[]{};
