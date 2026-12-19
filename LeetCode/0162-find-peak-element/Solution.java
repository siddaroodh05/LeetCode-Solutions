class Solution {
    public int findPeakElement(int[] nums) {

        
        int n=nums.length;
        if(n==1)return 0;
        int start=0;
        int end=nums.length-1;
        while(start < end){

            int mid=start+(end-start)/2;

            if(nums[mid+1]>nums[mid]){
                start=mid+1;
            }
            else {
                end=mid;
            }


        }

        return start;
        
    }
}