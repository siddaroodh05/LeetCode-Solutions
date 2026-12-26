class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> ans=new ArrayList<>();
        boolean[] used=new boolean[nums.length];
        Arrays.sort(nums);
        solve(nums,ans,used,new ArrayList<>());
        return ans;
        
        
    }
    void solve(int[] nums,List<List<Integer>> ans,boolean[] used,List<Integer> curr){
        if(curr.size()==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i])continue;
            if(i>0 && nums[i]==nums[i-1] && !used[i-1])continue;
            curr.add(nums[i]);
            used[i]=true;
            solve(nums,ans,used,curr);
            used[i]=false;
            curr.remove(curr.size()-1);

        }

    }
}