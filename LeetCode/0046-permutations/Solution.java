class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        boolean[] used=new boolean[nums.length];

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

            curr.add(nums[i]);

            used[i]=true;

            solve(nums,ans,used,curr);

            used[i]=false;

            curr.remove(curr.size()-1);
        }

    }
}