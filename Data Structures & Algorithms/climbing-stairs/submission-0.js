class Solution {
    /**
     * @param {number} n
     * @return {number}
     */
    climbStairs(n) {
      let lead = 1
      let trail = 1
      for(let i = 0; i< n - 1; i++){
        let temp = lead
        lead = lead + trail
        trail = temp
      }  
      return lead
    }
}
