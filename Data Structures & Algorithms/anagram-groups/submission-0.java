class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> groups = new HashMap<>();
        for(String s : strs){
            char[] acend = s.toCharArray();
            Arrays.sort(acend);
            String key = new String(acend);

            if(!groups.containsKey(key)){
                groups.put(key, new ArrayList<>());
                
            }
            groups.get(key).add(s);

        }
        return new ArrayList<>(groups.values());
    }
}
