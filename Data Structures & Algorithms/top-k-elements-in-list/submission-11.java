class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        PriorityQueue<Integer> minheap=new PriorityQueue<>(
            (a,b)->map.get(a)-map.get(b)
        );

        for(int num:map.keySet()){
            minheap.offer(num);

            if(minheap.size()>k){
                minheap.poll();
            }
        }

        int[] ans=new int[minheap.size()];

        for(int i=0;i<k;i++){
            ans[i]=minheap.poll();
        }

        return ans;
    }
}
