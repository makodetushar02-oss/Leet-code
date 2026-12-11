class Solution {
    class Pair implements Comparable<Pair> {
        String key;
        int val;
        Pair(String key,int val){
            this.key = key;
            this.val = val;
        }
        public int compareTo(Pair that){
            if(this.val != that.val){
                return Integer.compare(this.val , that.val);
            }
            return that.key.compareTo(this.key);
        }
    }
    public List<String> topKFrequent(String[] words, int k) {
        Map<String,Integer> map = new HashMap<>();
        for(String i : words){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(String key : map.keySet()){
            pq.offer(new Pair(key ,map.get(key)));
            if(pq.size()>k) pq.poll();
        }
        List<String> list = new ArrayList<>();
        while(!pq.isEmpty()){
            list.add(pq.poll().key);
        }
        Collections.reverse(list);
        return list;
    }
}