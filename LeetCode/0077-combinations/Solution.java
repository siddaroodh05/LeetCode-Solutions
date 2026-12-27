class Solution {
    public List<List<Integer>> combine(int n, int k) {
        
        List<List<Integer>> combinations=new ArrayList<>();
        backtrack(n,k,new ArrayList<>(),combinations,1);
        return combinations;
    }
    void backtrack(int n,int k,List<Integer> comb,List<List<Integer>> combinations,int start){
        if(comb.size()==k){
            combinations.add(new ArrayList<>(comb));
            return;
        }
        for(int i=start;i<=n;i++){
        comb.add(i);
        backtrack(n,k,comb,combinations,i+1);
        comb.remove(comb.size()-1);
        }        
       

    }
}
