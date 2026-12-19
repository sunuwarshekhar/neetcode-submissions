class Solution {
    Map<Integer, List<Integer>> map = new HashMap<>();
    Set<Integer> visited = new HashSet<>();
    int prev = 0;

    public boolean validTree(int n, int[][] edges) {
        if(n ==0 ) return true;
        for(int i = 0; i < n; i++) {
            map.put(i, new ArrayList<>());
        }
        for(int[] node : edges) {
            map.get(node[0]).add(node[1]);
            map.get(node[1]).add(node[0]);
        }
        return  dfs(0, -1) && visited.size() == n;
    }

    private boolean dfs(int i, int prev) {
        if (visited.contains(i)) return false;

        visited.add(i);
        for(int n : map.get(i)) {
            if(n == prev) continue;
            if(!dfs(n, i)) {
                return false;
            }
        }
        return true;
    }
}
