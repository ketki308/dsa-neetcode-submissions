class Solution {
    public int mySqrt(int x) {
        if(x==1) return 1;
        int ans=0;
        int left=0;
        int right=x/2;
        while(left<right){
            int mid=left+(right-left)/2;

            ans=mid;

            if((mid*mid)==x){
                return mid;
            }else if((mid*mid)<x){
                left=mid;
            }else{
                right=mid-1;
            }
        }
        return Math.min(ans,left);
    }
}