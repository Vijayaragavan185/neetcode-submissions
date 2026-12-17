class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer>  looks = new HashMap<>();
        
        for(int i=0; i<numbers.length; i++){
            int req = target - numbers[i];
            if(looks.getOrDefault(req,0) != 0){
                return new int[]{looks.get(req), i+1};
            }
            looks.put(numbers[i], i+1);
            
        }
        return new int[]{};
    }
}
