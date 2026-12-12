class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> anagrams = new HashMap<>();
        if(s.length() != t.length()){
            return false;
        }

        for(char ch : s.toCharArray()){
            anagrams.put(ch, anagrams.getOrDefault(ch,0)+1);
        }

        for(char ch : t.toCharArray()){
            if(!anagrams.containsKey(ch)){
                return false;
            }
           if(anagrams.containsKey(ch) && anagrams.getOrDefault(ch, 0)>0){
            anagrams.put(ch, anagrams.get(ch)-1);
           }else{
            return false;
           }
        }
        return true;
    }
}
