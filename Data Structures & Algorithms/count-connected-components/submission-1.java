class Solution {
    List<Integer> parent = new ArrayList<>();
    List<Integer> rank = new ArrayList<>();

    public int countComponents(int n, int[][] edges) {
        for(int i = 0; i< n; i++) {
            parent.add(i);
            rank.add(1);
        }
        int result = n; // every edge is its on parent
        for(int[] edge: edges) {
            int n1 = edge[0];
            int n2 = edge[1];

            result = result - union(n1, n2); 
        }
        return result;
    }

    private int find(int n) {
        while(n != parent.get(n)){
            //path compression algo i.e. every node point to single parent
            parent.set(n, parent.get(parent.get(n)));
            n = parent.get(n);
        }
        return n;
    }

    private int union (int n1, int n2) {
        int p1 = find(n1);
        int p2 = find(n2);

        if(p1 == p2) return 0;

        if(rank.get(p2) > rank.get(p1)){
            parent.set(p1, p2); 
            rank.set(p2, rank.get(p2) + rank.get(p1));
        }else{
            parent.set(p2,p1);
            rank.set(p1, rank.get(p1) + rank.get(p2));
        }
        return 1;
    }
    
}
