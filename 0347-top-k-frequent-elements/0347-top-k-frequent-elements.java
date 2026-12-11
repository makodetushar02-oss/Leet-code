class Solution {
    class Pair implements Comparable<Pair> {
        int key;
        int val;
        Pair(int key,int val){
            this.key = key;
            this.val = val;
        }
        public int compareTo(Pair that){
            return this.val - that.val;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int key : map.keySet()){
            pq.offer(new Pair(key ,map.get(key)));
            if(pq.size()>k) pq.poll();
        }
        int i= 0;
        int ans[] = new int[k];
        while(!pq.isEmpty()){
            Pair obj =  pq.poll();
            ans[i] =obj.key;
            i++;
        }
        return ans;
    }
}