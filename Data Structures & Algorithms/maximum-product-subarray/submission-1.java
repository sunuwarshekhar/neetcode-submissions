class Solution {
    public int maxProduct(int[] nums) {
        int currMax = nums[0];
        int currMin = nums[0];
        int result = nums[0];
        for(int i= 1; i < nums.length; i++ ){
            int n = nums[i];

            if(n < 0) {
                int temp = currMax;
                currMax = currMin;
                currMin = temp;
            }
            currMax = Math.max(currMax * n, n);
            currMin = Math.min(currMin * n, n);

            result = Math.max(result, currMax);
        }
        return result;
    }
}
