class Solution {
    public int[] searchRange(int[] nums, int target) {
         int first=leftmostoftarget(nums,target);
         int last=rightmostoftarget(nums,target);
         return new int[]{first,last};
       
    }
    public static int leftmostoftarget(int[] nums,int target){
        int start=0;
        int end=nums.length-1;
        int index=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]>=target){
               end=mid-1;  
            }
            else{
                start=mid+1;
            }
            if(nums[mid]==target)index=mid;
        }
        return index;
    }

     public static int rightmostoftarget(int[] nums,int target){
        int start=0;
        int end=nums.length-1;
        int index=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]<=target){
               start=mid+1;  
            }
            else{
                end=mid-1;
            }
            if(nums[mid]==target)index=mid;
        }
        return index;
    }

}