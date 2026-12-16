class WordDictionary {
    class TrieNode{
        TrieNode[] children=new TrieNode[26];
        boolean isEnd;
    }
    TrieNode root;
    public WordDictionary() {
        root=new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current=root;

        for(char c:word.toCharArray()){
            int index=c-'a';

            if(current.children[index]==null){
                current.children[index]=new TrieNode();
            }
            current=current.children[index];
        }
        current.isEnd=true;
    }

    public boolean search(String word) {
        return dfs(root,word,0);
    }

    private boolean dfs(TrieNode current,String word,int i){

        if(i==word.length()){
            return current.isEnd;
        }

        char c=word.charAt(i);

        if(c!='.'){
            int index=c-'a';

            if(current.children[index]==null){
                return false;
            }

            return dfs(current.children[index],word,i+1);
        }

        for(TrieNode child:current.children){
            if(child!=null && dfs(child,word,i+1)){
                return true;
            }
        }
        return false;
    }
}
