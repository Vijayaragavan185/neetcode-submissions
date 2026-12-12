class Solution {
    public int[] topKFrequent(int[] nums, int k) {
     Map<Integer, Integer> freq = new HashMap<>();
     PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(freq.get(a), freq.get(b)));

     for(int num : nums){
        freq.put(num, freq.getOrDefault(num, 0)+1);
     }   
     for(int num : freq.keySet()){
        pq.offer(num);

        if(pq.size()>k){
            pq.poll();
        }
     }
     int[] n = new int[k];
     for(int i = 0; i<k; i++){
        n[i] = pq.poll();
     }

     return n;

    }
}
