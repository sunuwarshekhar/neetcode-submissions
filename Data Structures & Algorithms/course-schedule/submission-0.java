class Solution {
    Map<Integer, List<Integer>> preMap = new HashMap<>();
    Set<Integer> visitedSet = new HashSet<>();

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for( int i = 0; i < numCourses; i++) {
            preMap.put(i, new ArrayList<>());
        }
        for( int[] pair : prerequisites){
            preMap.get(pair[0]).add(pair[1]);
        }

        for(int c = 0; c < numCourses; c++) {
            if(!dfs(c)) {
                return false;
            }
        }
        return true;

        
    }
    private boolean dfs(int course) {
        if(visitedSet.contains(course)) {
            return false;
        }
        if(preMap.get(course).isEmpty()){
            return true;
        }

        visitedSet.add(course);
        for(int prerequisite  : preMap.get(course)){
            if (!dfs(prerequisite)) {
                return false;
            }
        }
        visitedSet.remove(course);
        preMap.put(course, new ArrayList<>());
        return true;
    }

}
