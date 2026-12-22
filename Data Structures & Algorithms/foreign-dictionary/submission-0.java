class Solution {
    public String foreignDictionary(String[] words) {

        Map<Character, Set<Character>> adj = new HashMap<>();

        for (String word : words) {
            for (char c : word.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
            }
        }

        // Build graph edges
        for (int i = 0; i < words.length - 1; i++) {

            String w1 = words[i];
            String w2 = words[i + 1];
            int minLen = Math.min(w1.length(), w2.length());

            if (w1.length() > w2.length() &&
                w1.substring(0, minLen).equals(w2.substring(0, minLen))) {
                return "";
            }

            for (int j = 0; j < minLen; j++) {

                if (w1.charAt(j) != w2.charAt(j)) {
                    adj.get(w1.charAt(j)).add(w2.charAt(j));
                    break;
                }
            }
        }

        // 0 = unvisited, 1 = visiting, 2 = visited
        Map<Character, Integer> visit = new HashMap<>();

        List<Character> result = new ArrayList<>();

        for (char c : adj.keySet()) {
            if (dfs(c, adj, visit, result)) {
                return "";
            }
        }
        Collections.reverse(result);
        StringBuilder ans = new StringBuilder();
        for (char c : result) {
            ans.append(c);
        }
        return ans.toString();
    }

    private boolean dfs(
        char c,
        Map<Character, Set<Character>> adj,
        Map<Character, Integer> visit,
        List<Character> result
    ) {

        if (visit.containsKey(c)) {
            return visit.get(c) == 1;
        }

        visit.put(c, 1);

        for (char nei : adj.get(c)) {
            if (dfs(nei, adj, visit, result)) {
                return true;
            }
        }

        visit.put(c, 2);
        result.add(c);
        return false;
    }
}
