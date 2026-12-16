class Solution {
    public int numDecodings(String s) {
        Integer[] memo = new Integer[s.length()];
        return decode(s, 0, memo);
    }

    private int decode(String s, int i, Integer[] memo) {

        if(i == s.length()) return 1;
        if(s.charAt(i) == '0') return 0;

        if(memo[i] != null) return memo[i];

        int ways = decode(s, i + 1, memo);

        if(i + 1 < s.length()) {
            int two = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');
            if( two <= 26) {
                ways += decode(s, i + 2, memo);
            }
        }
        return memo[i] = ways;
    }
}
