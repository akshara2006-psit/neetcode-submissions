class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][] time=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(time[i],Integer.MAX_VALUE);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    dfs(grid,m,n,time,i,j,0);
                }
            }
        }
        int ans=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    if(time[i][j]==Integer.MAX_VALUE)
                    return -1;
                    ans=Math.max(ans,time[i][j]);
                }
            }
          
        }
          return ans;
    }
    void dfs(int[][] grid,int m, int n,int[][] time, int i, int j, int t){
        if(i<0 || i>=m || j<0 || j>=n || grid[i][j]==0)
        return ;
        if(time[i][j]<=t){
            return;
        }
        time[i][j]=t;
        dfs(grid,m,n,time,i+1,j,t+1);
        dfs(grid,m,n,time,i-1,j,t+1);
        dfs(grid,m,n,time,i,j-1,t+1);
        dfs(grid,m,n,time,i,j+1,t+1);
    }
}
