class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int a=nums.length/2;
        for(int i=0;i<a;i++){
            if(nums[i]==nums[a]){
                return false;
            }
        }
        for(int i=a+1;i<nums.length;i++){
            if(nums[i]==nums[a]){
                return false;
            }
        }
        return true;
    }
}