class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        PriorityQueue<Integer> minheap=new PriorityQueue<>(
            (a,b)->map.get(a)-map.get(b)
        );

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        for(int num:map.keySet()){
            minheap.offer(num);
            if(minheap.size()>k){
                minheap.poll();
            }
        }

        int[] res=new int[minheap.size()];

        for(int i=0;i<k;i++){
            res[i]=minheap.poll();
        }

        return res;
    }
}
