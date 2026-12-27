class Solution {
    public void rotate(int[][] matrix) {
        int left = 0;
        int right = matrix.length - 1;

        while (left < right) {
            for( int i = 0; i < right - left; i++) {
                int top = left;
                int bottom = right;

                //reverse order saves multiple temp assigning
                //hold topleft in temp
                int temp = matrix[top][left + i];

                //move bottom left to topleft
                matrix[top][left + i] = matrix[bottom - i][left];

                //move bottom right to bottomleft
                matrix[bottom - i][left] = matrix[bottom][right - i];

                //move top right to boottomright
                matrix[bottom][right - i] = matrix[top + i][right];

                //move topleft(temp) to topright
                matrix[top + i][right] = temp;
            }
            left++;
            right--;
        }
    }
}
