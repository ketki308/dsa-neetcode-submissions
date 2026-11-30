class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()) return false;
        int[] freq=new int[26];

        for(char c:s1.toCharArray()){
            freq[c-'a']++;
        }

        int left=0;
        for(int j=0;j<s2.length();j++){
            char c=s2.charAt(j);
            freq[c-'a']--;

            while(freq[c-'a']<0){
                char lc=s2.charAt(left);
                freq[lc-'a']++;
                left++;
            }

            if(j-left+1==s1.length()) return true;
        }
        return false;
    }
}
