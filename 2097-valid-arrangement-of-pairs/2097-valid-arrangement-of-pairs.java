class Solution {
    public int[][] validArrangement(int[][] pairs) {
        // Build graph and track degrees
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];
            graph.computeIfAbsent(start, k -> new ArrayDeque<>()).push(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        // Find start node: prefer node with outDegree - inDegree == 1
        int startNode = pairs[0][0];
        for (int node : outDegree.keySet()) {
            if (outDegree.get(node) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        List<int[]> ans = new ArrayList<>();
        euler(graph, startNode, ans);
        Collections.reverse(ans);

        return ans.stream().toArray(int[][]::new);
    }

    private void euler(Map<Integer, Deque<Integer>> graph, int u, List<int[]> ans) {
        Deque<Integer> neighbors = graph.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pop();
            euler(graph, v, ans);
            ans.add(new int[]{u, v});
        }
    }
}   