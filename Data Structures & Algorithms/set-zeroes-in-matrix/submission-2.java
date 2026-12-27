class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean rowZero = false;

        //dictate which rows/cols need to 0
        for( int r = 0; r < rows; r++) {
            for(int c = 0; c < cols; c++) {
                if(matrix[r][c] ==0){
                    matrix[0][c] = 0;
                    if( r > 0) {
                        matrix[r][0] = 0;
                    }else {
                        //we have dedicated rowZero for 1st row
                        rowZero = true;
                    }
                }

            }
        }

        //zero the inner using marked by above
        for( int r = 1; r < rows; r++){
            for( int c = 1; c < cols; c++) {
                if(matrix[0][c] == 0 || matrix[r][0] == 0) {
                    matrix[r][c] = 0;
                }
            }
        }

        //zero the first col
        if(matrix[0][0]  == 0) {
            for( int r = 0; r < rows; r++) {
                matrix[r][0] = 0;
            }
        }

        //zero first row
        if(rowZero) {
            for( int c = 0; c < cols; c++) {
                matrix[0][c] = 0;
            }
        }
    }
}
