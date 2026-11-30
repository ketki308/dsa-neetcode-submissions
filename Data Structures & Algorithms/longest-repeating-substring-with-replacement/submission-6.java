class Solution {
    public int characterReplacement(String s, int k) {
        int maxcount=0;
        int left=0;
        int[] freq=new int[26];
        int maxfreq=0;

        for(int i=0;i<s.length();i++){
            int index=s.charAt(i)-'A';
            freq[index]++;
            maxfreq=Math.max(maxfreq,freq[index]);

            while((i-left+1)-maxfreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            maxcount=Math.max(maxcount,i-left+1);
        }
        return maxcount;
    }
}
