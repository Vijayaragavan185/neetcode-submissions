class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> nonDup = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            if(!nonDup.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}