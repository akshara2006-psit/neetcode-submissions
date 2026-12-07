class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(String ch:tokens){
            char[] c=ch.toCharArray();
           if (!ch.equals("+") && !ch.equals("-") &&
                !ch.equals("*") && !ch.equals("/")) {

                st.push(Integer.parseInt(ch));
            }
            else{

                int b=st.pop();
                int a=st.pop();
                if(c[0]=='+'){
                    st.push(a+b);
                }
                else if(c[0]=='-'){
                    st.push(a-b);
                }
                else if(c[0]=='*'){
                    st.push(a*b);
                }
                else{
                    st.push(a/b);
                }
            }
        }
        return st.pop();
    }
}
