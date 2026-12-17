class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        dfs(n,0,0,res,sb);
        return res;
    }
    void dfs(int n,int open,int close,List<String> res,StringBuilder sb){
        if(sb.length()==2*n){
            res.add(sb.toString());
            return;
        }
        if(open<n){
            sb.append('(');
            dfs(n,open+1,close,res,sb);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            dfs(n,open,close+1,res,sb);
            sb.deleteCharAt(sb.length()-1);
        }

    }
}
