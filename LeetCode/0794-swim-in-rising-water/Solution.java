class Solution {
    public int swimInWater(int[][] grid) {
        int n= grid.length;
        int[][] maxtime=new int[n][n];
        for(int[] arr :maxtime){
            Arrays.fill(arr,Integer.MAX_VALUE);
        }
        int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};
        PriorityQueue<int[]> heap=new PriorityQueue<>((a,b)->Integer.compare(a[2],b[2]));
        heap.offer(new int[]{0,0,grid[0][0]});
        maxtime[0][0]=grid[0][0];
        while(!heap.isEmpty()){
            int[] current=heap.poll();
            int cr=current[0];
            int cc=current[1];
            for(int[] dr :dir){
                int r=dr[0]+cr;
                int c=dr[1]+cc;
                if(r<0 || c<0 || r==n || c==n)continue;
                int currtime=Math.max(grid[r][c],maxtime[cr][cc]);
                if(currtime < maxtime[r][c]){
                    maxtime[r][c]=currtime;
                    heap.offer(new int[]{r,c,currtime});
                }

            }

        }
        return maxtime[n-1][n-1];


    }
}