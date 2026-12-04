class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) return "";

        Map<Character, Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        int i=0, c=0, minLen = Integer.MAX_VALUE, start = -1;

        for(int j=0; j<s.length(); j++){
            char ch = s.charAt(j);

            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)-1);
                if(map.get(ch) >= 0) c++;
            }

            while(c == t.length()){
                if(j-i+1 < minLen){
                    minLen = j-i+1;
                    start = i;
                }

                //window shrink
                if(map.containsKey(s.charAt(i))){
                   map.put(s.charAt(i), map.get(s.charAt(i))+1);
                   if(map.get(s.charAt(i)) > 0) c--;
                }
                i++;
            }
        }

        if(minLen > s.length()) return "";
        
        return s.substring(start, start+minLen);
    }
}