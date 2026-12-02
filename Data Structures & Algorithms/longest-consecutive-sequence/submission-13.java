class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int maxnum=0;

        for(int i:nums){
            set.add(i);
        }


        for(int num:set){
            if(!set.contains(num-1)){
                int currnum=num;
                int count=1;

                while(set.contains(currnum+1)){
                    currnum++;
                    count++;
                }
                maxnum=Math.max(count,maxnum);

            }
        }
        return maxnum;
    }
}
