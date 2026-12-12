class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> dupChecks = new HashMap<>();
        for(int i =0; i<nums.length; i++){
            dupChecks.put(nums[i], dupChecks.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer, Integer> maps:dupChecks.entrySet()){
            if(maps.getValue()>1){
                return true;
            }
        }
        return false;
    }
}