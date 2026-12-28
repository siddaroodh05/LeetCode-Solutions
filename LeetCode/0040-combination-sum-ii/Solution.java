class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        backtrack(candidates,new ArrayList<>(),target,0,ans);
        return ans;
    }
    void backtrack(int[] candidates,List<Integer> comb, int target,int start, List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(comb));
            return;
        }
        if(target<0) return;

        for(int i=start;i<candidates.length;i++){
            if(i>start && candidates[i-1]==candidates[i])continue;
            if(candidates[i]>target) break;

            comb.add(candidates[i]);
            backtrack(candidates,comb,target-candidates[i],i+1,ans);
            comb.remove(comb.size()-1);
        }
    }
}
