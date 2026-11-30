class Solution {
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] islands=new boolean[n][m];
        int count=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if( grid[i][j]=='1' && !islands[i][j]){

                recursive(grid,islands,i,j);
                count++;
                }

            }
        }
        return count;

    }


    void recursive(char[][] grid,boolean[][] islands,int r,int c){
        int n=grid.length;
        int m=grid[0].length;
        if(r<0 ||r==n || c<0 || c==m)return ;

        if(grid[r][c]=='0' || islands[r][c])return ;

        islands[r][c]=true;

        recursive(grid,islands,r+1,c);
        recursive(grid,islands,r-1,c);
        recursive(grid,islands,r,c+1);
        recursive(grid,islands,r,c-1);

    
    }

}



//  int count = 0;
//         int n = grid.length;
//         int m = grid[0].length;
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 if (grid[i][j] == '1') {
//                     Queue<int[]> queue = new LinkedList<>();
//                     queue.offer(new int[] { i, j });
//                     grid[i][j] = '0';

//                     while (!queue.isEmpty()) {
//                         int[] arr = queue.poll();
//                         int r = arr[0];
//                         int c = arr[1];

//                         if (r > 0 && grid[r - 1][c] == '1') {
//                             queue.offer(new int[] { r - 1, c });
//                             grid[r - 1][c] = '0';
//                         }

//                         if (r < n - 1 && grid[r + 1][c] == '1') {
//                             queue.offer(new int[] { r + 1, c });
//                             grid[r + 1][c] = '0';
//                         }

//                         if (c > 0 && grid[r][c - 1] == '1') {
//                             queue.offer(new int[] { r, c - 1 });
//                             grid[r][c - 1] = '0';
//                         }

//                         if (c < m - 1 && grid[r][c + 1] == '1') {
//                             queue.offer(new int[] { r, c + 1 });
//                             grid[r][c + 1] = '0';
//                         }

//                     }
//                     count++;

//                 }
//             }
//         }
//         return count;