class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId;
                nextGroupId = nextGroupId + 1;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<List<Integer>>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<Integer>());
        }

        List<List<Integer>> groupAdj = new ArrayList<List<Integer>>();
        int[] groupIndegree = new int[nextGroupId];
        for (int g = 0; g < nextGroupId; g++) {
            groupAdj.add(new ArrayList<Integer>());
        }

        for (int v = 0; v < n; v++) {
            List<Integer> deps = beforeItems.get(v);
            for (int j = 0; j < deps.size(); j++) {
                int u = deps.get(j);
                itemAdj.get(u).add(v);
                itemIndegree[v] = itemIndegree[v] + 1;

                if (group[u] != group[v]) {
                    groupAdj.get(group[u]).add(group[v]);
                    groupIndegree[group[v]] = groupIndegree[group[v]] + 1;
                }
            }
        }

        List<Integer> groupOrder = topoSort(nextGroupId, groupAdj, groupIndegree);
        if (groupOrder.size() != nextGroupId) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(n, itemAdj, itemIndegree);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<List<Integer>>();
        for (int g = 0; g < nextGroupId; g++) {
            groupedItems.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < itemOrder.size(); i++) {
            int item = itemOrder.get(i);
            groupedItems.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int i = 0; i < groupOrder.size(); i++) {
            int g = groupOrder.get(i);
            List<Integer> itemsInGroup = groupedItems.get(g);
            for (int j = 0; j < itemsInGroup.size(); j++) {
                result[idx] = itemsInGroup.get(j);
                idx = idx + 1;
            }
        }

        return result;
    }

    private List<Integer> topoSort(int nodes, List<List<Integer>> adj, int[] indegree) {
        Queue<Integer> queue = new LinkedList<Integer>();
        for (int i = 0; i < nodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<Integer>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            List<Integer> neighbors = adj.get(curr);
            for (int i = 0; i < neighbors.size(); i++) {
                int next = neighbors.get(i);
                indegree[next] = indegree[next] - 1;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}