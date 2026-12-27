class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();

        solve(candidates,target,ans,new ArrayList<>(),0);
        return ans;

        
    }
    void solve(int[] candidates,int target,List<List<Integer>> ans,List<Integer> curr,int idx){
        int n=candidates.length;
        if(target<0)return;

        if(target==0){
           ans.add(new ArrayList<>(curr));
        }

        for(int i=idx;i<n;i++){

            if(candidates[i] >target)continue;

           target-=candidates[i];
           curr.add(candidates[i]);
           solve(candidates,target,ans,curr,i);
           target+=candidates[i];
           curr.remove(curr.size()-1);
        }

    }

}