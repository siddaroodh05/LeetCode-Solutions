class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int n=grid.length;
        int m=grid[0].length;

        boolean[][] visited=new boolean[n][m];
        int maxarea=0;

        for(int i=0;i<n;i++){

            for(int j=0;j<m;j++){

                if(!visited[i][j] && grid[i][j]==1){
                    maxarea=Math.max(maxarea,dfs(grid,i,j,visited));
                }

            }
        }
        return maxarea;
    }
    int dfs(int[][] grid,int r,int c,boolean[][] visited ){

        int n=grid.length;
        int m=grid[0].length;

        if(r<0 || c<0  || r==n || c==m || visited[r][c] || grid[r][c]==0 )return 0;
        
        visited[r][c]=true;

        return 1 + dfs(grid,r+1,c,visited)
        + dfs(grid,r-1,c,visited) 
        + dfs(grid,r,c+1,visited) 
        + dfs(grid,r,c-1,visited);

    }
}