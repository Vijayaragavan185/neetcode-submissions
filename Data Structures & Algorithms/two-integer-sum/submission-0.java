
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> sums = new HashMap<>();
        

        for(int i = 0; i<nums.length; i++){
            int b= target - nums[i];
            if(sums.containsKey(b)){
                return new int[]{sums.get(b),i};
            }
            sums.put(nums[i], i);
        }
        return new int[]{};
    }
}
