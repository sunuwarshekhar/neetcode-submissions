class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int left = 0, right = matrix[0].length;
        int top = 0, bottom = matrix.length;

        while(left < right && top < bottom) {
            //loop through top row to output
            for(int i = left; i< right; i++) {
                res.add(matrix[top][i]);
            }
            top++;

            //loop through right col to extract el
            for(int i = top; i< bottom; i++) {
                res.add(matrix[i][right-1]);
            }
            right--;

            // a single row or column may already be used up
            if(!(left < right && top < bottom)) break;

            //loop through bottom row to extract el
            for(int i=right -1; i >= left; i-- ){
                res.add(matrix[bottom - 1][i]);
            }
            bottom -= 1;

            //get every el in left col
            for( int i = bottom - 1; i >= top; i--) {
                res.add(matrix[i][left]);
            }
            left++;
        } 
        return res;

    }
}
