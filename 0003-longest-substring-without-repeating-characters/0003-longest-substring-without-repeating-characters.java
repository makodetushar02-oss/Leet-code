class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int i =0;   
        int maxlen = 0, len =0;
        for(int j = 0; j< s.length();){
        if(!set.contains(s.charAt(j))){
            set.add(s.charAt(j));
            len = j - i +1;
            maxlen = Math.max(len,maxlen);
            j++;
        }
        else{
            set.remove(s.charAt(i));
            i++;
        }
        }
        return maxlen;
    }
}