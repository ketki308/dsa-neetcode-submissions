class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();

        for(String op:operations){
            if(op.equals("+")){
                int first=st.pop();
                int second=st.peek();
                int c=first+second;
                st.push(first);
                st.push(c);
            }else if(op.equals("C")){
                st.pop();
            }else if(op.equals("D")){
                int c=st.peek();
                st.push(c*2);
            }else{
                st.push(Integer.parseInt(op));
            }
        }

        int res=0;
        int n=st.size();
        for(int i=0;i<n;i++){
            res+=st.pop();
        }

        return res;
    }
}