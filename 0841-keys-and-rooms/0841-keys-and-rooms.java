class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        int count = dfs(0, rooms, visited);
        
        return count == n;
    }
    
    private int dfs(int curr, List<List<Integer>> rooms, boolean[] visited) {
        visited[curr] = true;
        int visitedRooms = 1;
        for (int key : rooms.get(curr)) {
            if (!visited[key]) {
                visitedRooms += dfs(key, rooms, visited);
            }
        }
        return visitedRooms;
    }
}