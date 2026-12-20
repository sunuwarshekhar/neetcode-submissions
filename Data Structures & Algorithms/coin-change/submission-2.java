class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1]; // make it unreachable
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for(int a = 1; a <= amount; a++) {
            for( int coin : coins ) {
                if(coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1); // to find the no. of coin of req., 1 denotes the kind
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }
}
