class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> maps = new HashMap<>();
        PriorityQueue<Integer> priority = new PriorityQueue<>((a,b) -> Integer.compare(maps.get(a), maps.get(b)));
        for(int num : nums){
            maps.put(num, maps.getOrDefault(num, 0)+1);
        }
        for(int num : maps.keySet()){
            priority.offer(num);
            if(priority.size()>k){
                priority.poll();
            }
        }
        int[] n = new int[k];
        for(int i= 0; i<k; i++){
            n[i] = priority.poll();
        }
        return n;

    }
}
