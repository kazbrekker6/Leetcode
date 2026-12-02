class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(List<Integer> pair : pairs){
            int a = pair.get(0);
            int b = pair.get(1);

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] visited = new boolean[n];

        char[] result = s.toCharArray();

        for(int i = 0; i < n; i++){
            if(!visited[i]){
                List<Integer> indices = new ArrayList<>();

                dfs(i, adj, visited, indices);

                List<Character> chars = new ArrayList<>();

                for(int index: indices){
                    chars.add(result[index]);
                }

                Collections.sort(indices);
                Collections.sort(chars);

                for(int j = 0; j < indices.size(); j++){
                    result[indices.get(j)] = chars.get(j);
                }
            }
        }
        return new String(result);
    }

    private void dfs(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> indices){
        visited[node] = true;
        indices.add(node);

        for(int neighbour : adj.get(node)){
            if(!visited[neighbour]){
                dfs(neighbour, adj, visited, indices);
            }
        }
    }
}