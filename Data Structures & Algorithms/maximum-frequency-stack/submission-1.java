class FreqStack {
    private Map<Integer,Integer> freq;
    private Map<Integer,Stack<Integer>> group;
    private int maxfreq;
    public FreqStack() {
        freq=new HashMap<>();
        group=new HashMap<>();
        maxfreq=0;
    }
    
    public void push(int val) {
        int f=freq.getOrDefault(val,0)+1;

        freq.put(val,f);

        if(f>maxfreq){
            maxfreq=f;
        }

        group.computeIfAbsent(f,k->new Stack<>()).push(val);
    }
    
    public int pop() {
        Stack<Integer> st=group.get(maxfreq);

        int val=st.pop();

        freq.put(val,freq.get(val)-1);

        if(st.isEmpty()){
            maxfreq--;
        }

        return val;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */