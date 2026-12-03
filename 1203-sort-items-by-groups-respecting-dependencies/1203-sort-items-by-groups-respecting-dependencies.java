class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign new group IDs to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        // Build group graph and item graph
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] groupInDegree = new int[m];
        int[] itemInDegree = new int[n];

        for (int i = 0; i < m; i++) groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int pre : beforeItems.get(i)) {
                if (group[pre] == group[i]) {
                    itemGraph.get(pre).add(i);
                    itemInDegree[i]++;
                } else {
                    groupGraph.get(group[pre]).add(group[i]);
                    groupInDegree[group[i]]++;
                }
            }
        }

        // Topo sort groups
        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree, m);
        if (groupOrder.size() != m) return new int[]{};

        // For each group in order, topo sort its items
        List<Integer> result = new ArrayList<>();
        for (int g : groupOrder) {
            List<Integer> items = new ArrayList<>();
            for (int i = 0; i < n; i++) if (group[i] == g) items.add(i);
            List<Integer> itemOrder = topoSortWithinGroup(items, itemGraph, itemInDegree);
            if (itemOrder.size() != items.size()) return new int[]{};
            result.addAll(itemOrder);
        }

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) ans[i] = result.get(i);
        return ans;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int size) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < size; i++) if (inDegree[i] == 0) q.add(i);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int node = q.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) q.add(next);
            }
        }
        return order;
    }

    private List<Integer> topoSortWithinGroup(List<Integer> items,
                                               List<List<Integer>> itemGraph,
                                               int[] itemInDegree) {
        Queue<Integer> q = new LinkedList<>();
        for (int item : items) if (itemInDegree[item] == 0) q.add(item);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int node = q.poll();
            order.add(node);
            for (int next : itemGraph.get(node)) {
                if (groupOf(next) != groupOf(node)) continue; // only within group
                if (--itemInDegree[next] == 0) q.add(next);
            }
        }
        return order;
    }

    // Simplified: in a real solution, track group membership in a map
    private int groupOf(int node) { return 0; } // placeholder – use a map in full impl
}   