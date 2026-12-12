class Solution {
    class Pair implements Comparable<Pair>{
        int x,y;
        Pair(int x, int y){
            this.x = x;
            this.y = y;
        }
        public int compareTo(Pair that){
            return that.getDistance() - this.getDistance();
        }
        public int getDistance(){
            return x*x + y*y;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int[] i : points){
            int x = i[0], y = i[1];
            pq.offer(new Pair(x,y));
            if(pq.size() > k){
                pq.poll();
            }

        }
        int[][] ans = new int[k][2];
        for(int i = 0; i < k; i++){
            Pair p = pq.poll();
            ans[i][0] = p.x;
            ans[i][1] = p.y;
        } 
        return ans;
    }
}