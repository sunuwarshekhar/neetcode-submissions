class Solution {
    Set<Integer> visited = new HashSet<>();
    Map<Integer, List<Integer>> map = new HashMap<>();

    public boolean validTree(int n, int[][] edges) {
        for(int i = 0; i< n; i++) {
            map.put(i , new ArrayList<>());
        }

        for(int[] node : edges) {
            map.get(node[0]).add(node[1]);
            map.get(node[1]).add(node[0]);
        }
        return dfs(0, -1) && n == visited.size();
    }

    private boolean dfs(int currNode, int prev) {
        if(visited.contains(currNode)) return false; // cycle
        visited.add(currNode);
        for(int n : map.get(currNode)) {
            if(n == prev) continue;
            if(!dfs(n, currNode)){
                return false;
            };
        }
        return true;

    }
}
