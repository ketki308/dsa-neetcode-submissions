class Solution {
    public int climbStairs(int n) {
        int prev2=1;
        int prev1=2;
        if(n<2) return 1;
        
        for(int i=2;i<n;i++){
            prev1+=prev2;

            prev2=prev1;

        }
        return prev1;
    }
}
