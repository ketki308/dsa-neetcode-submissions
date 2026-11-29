class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxcount=0;
        int left=0;
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(map.containsKey(c)){
                left=map.get(c)+1;
            }
            else{
                map.put(c,i);
                maxcount=Math.max(maxcount,i-left+1);

            }
            
        }
        return maxcount;
    }
}
