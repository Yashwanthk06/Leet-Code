class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> a = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        int i=0;
        for(i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        i=0;
        while(i<nums.length){
            if(set.contains(i+1)){
                i++;
            }
            else{
                a.add(i+1);
                i++;
            }
        }
        return a;
    }
}