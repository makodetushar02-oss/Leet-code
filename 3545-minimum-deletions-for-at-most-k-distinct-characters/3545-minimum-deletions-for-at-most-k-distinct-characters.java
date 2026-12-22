class Solution {
    public int minDeletion(String s, int k) {
        Map<Character , Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(map.values());
        int deletion = 0;
        while(pq.size() > k){
            deletion += pq.poll();
        }
        return deletion;
    }
}