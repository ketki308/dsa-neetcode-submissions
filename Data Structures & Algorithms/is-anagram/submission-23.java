class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();

        if(s.length()!=t.length()) return false;

        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(char c:t.toCharArray()){
            if(map.containsKey(c)){
                if(map.get(c)>0){
                    map.put(c,map.getOrDefault(c,0)-1);
                }
                if(map.get(c)==0){
                    map.remove(c);
                }
            }
        }

        return map.isEmpty();
    }
}
