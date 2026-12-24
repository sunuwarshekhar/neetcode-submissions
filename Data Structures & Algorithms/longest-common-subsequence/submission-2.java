class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        return dfs(0, 0, text1, text2, new Integer[text1.length()][text2.length()]);
    }   

    private int dfs(int i, int j, String m, String n, Integer[][] memo) {
        if(i == m.length() || j == n.length()) return 0;
        if(memo[i][j] != null) return memo[i][j];
        if(m.charAt(i) == n.charAt(j)) {
            memo[i][j] = 1 + dfs(i + 1, j + 1, m, n, memo);
        } else{
            memo[i][j] = Math.max(dfs(i + 1, j, m, n, memo), dfs(i, j + 1, m, n, memo));
        }
        return memo[i][j];

    }
}
