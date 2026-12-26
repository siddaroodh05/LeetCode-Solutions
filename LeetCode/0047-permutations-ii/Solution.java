class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
       boolean[] flags=new boolean[nums.length];
       List<List<Integer>> permutations=new ArrayList<>();
       Arrays.sort(nums);
       backtrack(nums,flags,permutations,new ArrayList<>(),0);
       return permutations;

        
    }

    void backtrack(int[] nums,boolean[] flags, List<List<Integer>> permutations,List<Integer> path,int idx){
        if(idx==nums.length){
            permutations.add(new ArrayList<>(path));
            return;
        }

        for(int i=0;i<flags.length;i++){
             if(flags[i] )continue;

            if(i>0 && (nums[i]==nums[i-1] && !flags[i-1] ))continue;
            path.add(nums[i]);
            flags[i]=true;
             backtrack(nums,flags,permutations,path,idx+1);
             
             path.remove(path.size()-1);
             flags[i]=false;
        }
    }

}