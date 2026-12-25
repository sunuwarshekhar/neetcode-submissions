class Solution {
    public int maxSubArray(int[] nums) {
        int maxSub = nums[0];
        Integer currSum = 0;

        for(int i = 0; i< nums.length; i++) {
            if(currSum < 0) {
                currSum = 0;
            }
            currSum += nums[i];
            maxSub = Math.max(maxSub, currSum);
        }
        return maxSub;
    }
}
