class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() -1;
        while(i<j){
            char right = Character.toLowerCase(s.charAt(i));
            char left = Character.toLowerCase(s.charAt(j));
            if(!Character.isLetterOrDigit(right)){
                i++;
            }else if(!Character.isLetterOrDigit(left)){
                j--;
            }else{

                if(right != left){
                    return false;

                } 
                i++;
                j--;
            }
            
        }
        return true;
    }
}
