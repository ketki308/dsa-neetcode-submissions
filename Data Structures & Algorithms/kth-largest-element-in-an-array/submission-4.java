class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int ans=0;
        for(int num:nums){
            pq.offer(num);
            if(pq.size()==k){
                ans=pq.poll();
            }
        }
        return ans;
    }
}
