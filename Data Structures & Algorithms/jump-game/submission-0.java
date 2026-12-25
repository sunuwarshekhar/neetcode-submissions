class Solution {
    public boolean canJump(int[] nums) {
        int pos = nums.length - 1;

        for( int i = nums.length - 2; i >= 0; i--) {
            if(i + nums[i] >= pos) {
                pos = i;
            }
        }

        if(pos == 0) return true;
        return false;
    }
}
