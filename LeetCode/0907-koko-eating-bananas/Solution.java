class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lb=1;
        int ub=0;
        
      for(int i=0;i<piles.length;i++){
           ub=Math.max(ub,piles[i]);
      }
      int result=ub;  
      while(lb<=ub){
        int mid=lb+(ub-lb)/2;
        long hour=0;
        for(int pile:piles){
               hour+=(pile+mid-1)/mid;
        }
        if(hour>h){
            lb=mid+1;
        }
        else{
            result=mid;
            ub=mid-1;
        }
      }
 return result;
    }
}