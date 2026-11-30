class Solution {
    public int numIslands(char[][] grid) {

        boolean[][] visited=new boolean[grid.length][grid[0].length];
        int n=grid.length;
        int m=grid[0].length;
        int ans=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(!visited[i][j] && grid[i][j]=='1'){

                 dfs(grid,i,j,visited);
                 ans++;

                }

            }
        }
        return ans;

           
    }

    void dfs(char[][] grid,int r,int c,boolean[][] visited){
        int n=grid.length;
        int m=grid[0].length;
        if(r < 0 || c < 0 || r==n || c==m || visited[r][c] || grid[r][c]=='0')return ;
        visited[r][c]=true;
        dfs(grid,r+1,c,visited);
        dfs(grid,r-1,c,visited);
        dfs(grid,r,c+1,visited);
        dfs(grid,r,c-1,visited);

    }
}