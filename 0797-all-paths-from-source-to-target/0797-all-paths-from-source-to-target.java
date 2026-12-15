class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        ddfs(graph,ans,list,0);
        return ans;
    }
    public void ddfs(int[][] graph, List<List<Integer>> ans,List<Integer> list ,int n){
        list.add(n);
       if(n == graph.length-1){
         ans.add(new ArrayList(list));
       }
        for(int val : graph[n]){
                ddfs(graph,ans,list,val);
        }
        list.remove(list.size() - 1);
    }
}